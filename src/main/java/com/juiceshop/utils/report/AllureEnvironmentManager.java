package com.juiceshop.utils.report;

import com.juiceshop.utils.logs.LogsManager;
import com.google.common.collect.ImmutableMap;

import java.io.File;

import static com.juiceshop.utils.dataReader.PropertyReader.getProperty;
import static com.github.automatedowl.tools.AllureEnvironmentWriter.allureEnvironmentWriter;

public class AllureEnvironmentManager {

public static void setEnvronmentVariables(){
    allureEnvironmentWriter(
            ImmutableMap.<String, String>builder()
                    .put("OS", getProperty("os.name"))
                    .put("Java Version", getProperty("java.runtime.version"))
                    .put("User Name", getProperty("user.name"))
                    .put("Browser", getProperty("browserType"))
                    .put("Execution Type", getProperty("executionType"))
                    .put("URL", getProperty("baseUrlWeb"))
                    .build(),(AllureConstant.RESULTS_FOLDER + File.separator)
    );

    LogsManager.info("Allure Environment Variables are set successfully");
    AllureBinaryManager.downloadAndExtract();
}
}
