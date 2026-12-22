
package com.juiceshop;

import com.juiceshop.utils.dataReader.PropertyReader;
import com.juiceshop.utils.logs.LogsManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class FileUtils {

    private static final Path USER_DIR =
            Path.of(System.getProperty("user.dir")).toAbsolutePath().normalize();

    private FileUtils() {
        // Private constructor to prevent instantiation
    }

    // Resolve path relative to project root
    public static Path resolveProjectPath(String path) {

        Path requestedPath = Path.of(path);

        if (requestedPath.isAbsolute()) {
            return requestedPath.normalize();
        }

        // Remove leading separators so "/test-output" is treated
        // as a project-relative path when passed to this utility.
        String relativePath = path.replaceFirst("^[\\\\/]+", "");

        return USER_DIR.resolve(relativePath).normalize();
    }

    // Renaming File
    public static void renameFile(String oldName, String newName) {

        try {
            Path source = resolveProjectPath(oldName);

            if (!Files.exists(source)) {
                LogsManager.error("Source file does not exist: " + source);
                return;
            }

            Path destination = source.resolveSibling(newName);

            if (!source.equals(destination)) {

                Files.move(
                        source,
                        destination,
                        StandardCopyOption.REPLACE_EXISTING
                );

                LogsManager.info(
                        "Target File Path: " + source,
                        "File was renamed to " + destination
                );

            } else {
                LogsManager.info(
                        "Target File Path: " + source,
                        "Already has desired name " + newName
                );
            }

        } catch (IOException e) {
            LogsManager.error("Error renaming file: " + e.getMessage());
        }
    }

    // Creating Directory
    public static void createDirectory(String path) {

        try {
            Path directory = resolveProjectPath(path);

            Files.createDirectories(directory);

            LogsManager.info("Directory created/verified: " + directory);

        } catch (IOException e) {
            LogsManager.error(
                    "Error creating directory: " + path + " - " + e.getMessage()
            );
        }
    }

    // Force Delete
    public static void forceDelete(File file) {
        try {
            org.apache.commons.io.FileUtils.forceDelete(file);
            LogsManager.info("File deleted: " + file.getAbsolutePath());

        } catch (Exception e) {
            LogsManager.error(
                    "Failed to delete file: " + file.getAbsolutePath(),
                    e.getMessage()
            );
        }
    }

    // Cleaning Directory
    public static void cleanDirectory(File file) {

        try {
            org.apache.commons.io.FileUtils.cleanDirectory(file);

        } catch (Exception e) {
            LogsManager.error(
                    "Error cleaning directory: " + file.getAbsolutePath()
                            + " - " + e.getMessage()
            );
        }
    }

    // Copying Directory
    public static void copyDirectory(File sourcePath, File destinationPath) {

        try {
            Path srcDir = sourcePath.toPath().isAbsolute()
                    ? sourcePath.toPath()
                    : resolveProjectPath(sourcePath.getPath());

            Path destDir = destinationPath.toPath().isAbsolute()
                    ? destinationPath.toPath()
                    : resolveProjectPath(destinationPath.getPath());

            if (Files.exists(srcDir) && Files.isDirectory(srcDir)) {

                org.apache.commons.io.FileUtils.copyDirectory(
                        srcDir.toFile(),
                        destDir.toFile()
                );

                LogsManager.info(
                        "Directory copied successfully from "
                                + srcDir + " to " + destDir
                );

            } else {
                LogsManager.warn(
                        "Source directory does not exist: " + srcDir
                );
            }

        } catch (Exception e) {
            LogsManager.error(
                    "Error copying directory: " + e.getMessage()
            );
        }
    }

    public static class OSUtils {

        public enum OS {
            WINDOWS, MAC, LINUX, OTHER
        }

        public static OS getCurrentOS() {

            String os = PropertyReader.getProperty("os.name").toLowerCase();

            if (os.contains("win")) return OS.WINDOWS;
            else if (os.contains("mac")) return OS.MAC;
            else if (os.contains("nix") || os.contains("nux")
                    || os.contains("aix")) return OS.LINUX;
            else return OS.OTHER;
        }
    }

    // Check if the file exists in downloads directory
    public static boolean isFileExists(String fileName) {

        Path downloadDirectory = resolveProjectPath(
                "src/test/resources/downloads"
        );

        Path file = downloadDirectory.resolve(fileName);

        LogsManager.info("Download Directory: " + downloadDirectory);
        LogsManager.info("File Name: " + fileName);
        LogsManager.info("Absolute Path: " + file.toAbsolutePath());
        LogsManager.info("File Exists: " + Files.exists(file));

        return Files.exists(file) && Files.isRegularFile(file);
    }
}
