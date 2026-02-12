package Constants;

import Utils.PropertyLoader;

import java.io.File;

public class FrameworkConstants {

    public static String BASE_DIR = System.getProperty("user.dir") + File.separator;
    public static Long WAIT_PAGE_LOADED = Long.parseLong(PropertyLoader.getProperty("WAIT_PAGE_LOADED"));
    public static String ACTIVE_PAGE_LOADED = PropertyLoader.getProperty("ACTIVE_PAGE_LOADED");
    public static int WAIT_SLEEP_STEP = Integer.parseInt(PropertyLoader.getProperty("WAIT_SLEEP_STEP"));
    public static int EXPLICIT_WAIT = Integer.parseInt(PropertyLoader.getProperty("EXPLICIT_WAIT"));
    public static boolean HEADLESS = Boolean.valueOf(PropertyLoader.getProperty("HEADLESS"));
    public static int IMPLICIT_WAIT = Integer.parseInt(PropertyLoader.getProperty("IMPLICIT_WAIT"));
    public static String OVERRIDE_REPORTS =  PropertyLoader.getProperty("OVERRIDE_REPORTS");
    public static final String EXTENT_REPORT_FILE_NAME = PropertyLoader.getProperty("EXTENT_REPORT_NAME")+".html";
    public static final String EXTENT_REPORT_FOLDER = BASE_DIR+PropertyLoader.getProperty("EXTENT_REPORT_FOLDER");
    public static final String OPEN_REPORTS_AFTER_EXECUTION =  PropertyLoader.getProperty("OPEN_REPORTS_AFTER_EXECUTION");

    public static final String BROWSER =  PropertyLoader.getProperty("BROWSER");
    public static final String APP_URL =  PropertyLoader.getProperty("APP_URL");
    public static final String USER_NAMES =  PropertyLoader.getProperty("USERNAME");
    public static final String PASSWORDS =  PropertyLoader.getProperty("PASSWORD");
    public static final String ENVIRONMENT =  PropertyLoader.getProperty("ENVIRONMENT");

}
