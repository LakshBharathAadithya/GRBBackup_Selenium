package Utils;

import Constants.FrameworkConstants;
import DriverFactory.DriverManager;
import com.github.automatedowl.tools.AllureEnvironmentWriter;
import com.google.common.collect.ImmutableMap;
import io.qameta.allure.Attachment;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.json.Json;

import java.awt.*;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class AllureManager {

    static String allurePath = System.getProperty("allure.results.directory");


    public static void setAllureEnvironmentInfo(){
        AllureEnvironmentWriter.allureEnvironmentWriter(
                ImmutableMap.<String, String>builder().
                        put("OS_NAME", System.getProperty("os.name"))
                        .put("BROWSER", FrameworkConstants.BROWSER)
                        .put("APP_URL", FrameworkConstants.APP_URL)
                        .put("ENVIRONMENT", FrameworkConstants.ENVIRONMENT)
                        .put("USER_NAME", FrameworkConstants.USER_NAMES)
                        .put("HEADLESS", String.valueOf(FrameworkConstants.HEADLESS))
                .build());
    }

    @Attachment(value="Failure Screenshot", type = "image/png")
    public static byte[] takeScreenshotAtFailure(){
        try {
            return ((TakesScreenshot) DriverManager.getInstance().getDriver())
                    .getScreenshotAs(OutputType.BYTES);
        }catch (Exception e){
            e.getMessage();
        }
        return new byte[0];
    }

    public static void createExecutorJson() throws IOException {
        Map<String, String>executorMap = new HashMap<>();
        executorMap.put("OS.NAME", System.getProperty("os.name"));
        executorMap.put("BROWSER", FrameworkConstants.BROWSER);
        executorMap.put("TYPE", "jenkins");
        executorMap.put("ENVIRONMENT", FrameworkConstants.ENVIRONMENT);
        executorMap.put("USER_NAME", FrameworkConstants.USER_NAMES);
        executorMap.put("HEADLESS", String.valueOf(FrameworkConstants.HEADLESS));

        FileWriter fw = new FileWriter(allurePath+ File.separator+"executor.json");
        fw.write(new Json().toJson(executorMap));
        fw.flush();
    }

    public static byte[] takeStepScreenshot() throws IOException {
        try {
            return ((TakesScreenshot) DriverManager.getInstance().getDriver()).getScreenshotAs(OutputType.BYTES);
        } catch (Exception ex) {
            ex.printStackTrace();
        }
        return new byte[0];
    }
}
