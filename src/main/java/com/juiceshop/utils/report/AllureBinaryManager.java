
package com.juiceshop.utils.report;

import com.juiceshop.utils.logs.LogsManager;
import org.apache.commons.lang3.SystemUtils;
import org.jsoup.Jsoup;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.nio.file.attribute.PosixFilePermission;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

public class AllureBinaryManager {

    private static final int CONNECTION_TIMEOUT = 15000;
    private static final int READ_TIMEOUT = 60000;

    public static void downloadAndExtract() {

        try {
            Path executable = getExcutable();

            if (Files.isRegularFile(executable)) {
                setExecutePermission(executable);
                LogsManager.info("Allure binary already exists: " + executable);
                return;
            }

            Files.createDirectories(AllureConstant.EXTRACTION_DIR);

            Path zipPath = downloadZip();

            extractZip(zipPath);

            if (!Files.isRegularFile(executable)) {
                throw new IOException(
                        "Allure executable was not found: " + executable
                );
            }

            setExecutePermission(executable);

            LogsManager.info(
                    "Allure downloaded and configured successfully: " + executable
            );

        } catch (Exception e) {

            LogsManager.error(
                    "Failed to prepare Allure: " + e.getMessage()
            );

            throw new IllegalStateException(
                    "Could not prepare Allure executable", e
            );
        }
    }

    public static Path getExcutable() {

        String version = LazyHolder.VERSION;

        Path binaryPath = AllureConstant.EXTRACTION_DIR
                .resolve("allure-" + version)
                .resolve("bin")
                .resolve("allure");

        return SystemUtils.IS_OS_WINDOWS
                ? binaryPath.resolveSibling("allure.bat")
                : binaryPath;
    }

    private static void setExecutePermission(Path executable)
            throws IOException {

        if (SystemUtils.IS_OS_WINDOWS) {
            return;
        }

        try {

            Set<PosixFilePermission> permissions =
                    Files.getPosixFilePermissions(executable);

            permissions.add(PosixFilePermission.OWNER_EXECUTE);
            permissions.add(PosixFilePermission.GROUP_EXECUTE);
            permissions.add(PosixFilePermission.OTHERS_EXECUTE);

            Files.setPosixFilePermissions(executable, permissions);

        } catch (UnsupportedOperationException e) {

            if (!executable.toFile().setExecutable(true, false)) {
                throw new IOException(
                        "Could not set execute permission: " + executable, e
                );
            }
        }

        if (!Files.isExecutable(executable)) {
            throw new IOException(
                    "Allure file is not executable: " + executable
            );
        }

        LogsManager.info("Allure execute permission configured");
    }

    private static class LazyHolder {

        static final String VERSION = resolveVersion();

        private static String resolveVersion() {

            try {

                String url = Jsoup.connect(
                                "https://github.com/allure-framework/allure2/releases/latest"
                        )
                        .followRedirects(true)
                        .timeout(15000)
                        .execute()
                        .url()
                        .toString();

                String marker = "/tag/";

                int index = url.lastIndexOf(marker);

                if (index == -1) {
                    throw new IOException(
                            "Could not find Allure version in URL: " + url
                    );
                }

                String version = url.substring(index + marker.length());

                if (version.isBlank()) {
                    throw new IOException("Allure version is empty");
                }

                LogsManager.info("Resolved Allure version: " + version);

                return version;

            } catch (Exception e) {

                throw new IllegalStateException(
                        "Failed to resolve Allure version: " + e.getMessage(), e
                );
            }
        }
    }

    private static Path downloadZip() throws IOException {

        String version = LazyHolder.VERSION;

        String url = AllureConstant.ALLURE_ZIP_BASE_URL
                + version
                + "/allure-commandline-"
                + version
                + ".zip";

        Path zipFile = AllureConstant.EXTRACTION_DIR
                .resolve("Allure-" + version + ".zip");

        Path tempFile = zipFile.resolveSibling(
                zipFile.getFileName() + ".part"
        );

        Files.createDirectories(AllureConstant.EXTRACTION_DIR);

        if (Files.isRegularFile(zipFile) && Files.size(zipFile) > 0) {
            return zipFile;
        }

        Files.deleteIfExists(tempFile);

        LogsManager.info("Downloading Allure: " + url);

        HttpURLConnection connection = null;

        try {

            connection = (HttpURLConnection)
                    new URL(url).openConnection();

            connection.setConnectTimeout(CONNECTION_TIMEOUT);
            connection.setReadTimeout(READ_TIMEOUT);
            connection.setInstanceFollowRedirects(true);
            connection.setRequestMethod("GET");

            int responseCode = connection.getResponseCode();

            if (responseCode != HttpURLConnection.HTTP_OK) {
                throw new IOException(
                        "Allure download failed. HTTP status: " + responseCode
                );
            }

            try (var inputStream = connection.getInputStream()) {
                Files.copy(inputStream, tempFile);
            }

            if (Files.size(tempFile) == 0) {
                throw new IOException("Downloaded Allure ZIP is empty");
            }

            Files.move(
                    tempFile,
                    zipFile,
                    StandardCopyOption.REPLACE_EXISTING
            );

            LogsManager.info("Allure ZIP downloaded successfully");

            return zipFile;

        } finally {

            if (connection != null) {
                connection.disconnect();
            }

            Files.deleteIfExists(tempFile);
        }
    }

    private static void extractZip(Path zipPath) throws IOException {

        if (!Files.isRegularFile(zipPath) || Files.size(zipPath) == 0) {
            throw new IOException("Invalid or empty Allure ZIP: " + zipPath);
        }

        Path extractionRoot = AllureConstant.EXTRACTION_DIR
                .toAbsolutePath()
                .normalize();

        Files.createDirectories(extractionRoot);

        LogsManager.info("Extracting Allure ZIP: " + zipPath);

        try (ZipInputStream zipInputStream =
                     new ZipInputStream(Files.newInputStream(zipPath))) {

            ZipEntry entry;

            while ((entry = zipInputStream.getNextEntry()) != null) {

                Path filePath = extractionRoot
                        .resolve(entry.getName())
                        .normalize();

                // Prevent Zip Slip attacks
                if (!filePath.startsWith(extractionRoot)) {
                    throw new IOException(
                            "Invalid ZIP entry: " + entry.getName()
                    );
                }

                if (entry.isDirectory()) {

                    Files.createDirectories(filePath);

                } else {

                    Files.createDirectories(filePath.getParent());

                    Files.copy(
                            zipInputStream,
                            filePath,
                            StandardCopyOption.REPLACE_EXISTING
                    );
                }

                zipInputStream.closeEntry();
            }
        }

        LogsManager.info("Allure ZIP extracted successfully");
    }
}
