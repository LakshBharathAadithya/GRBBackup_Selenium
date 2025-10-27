package Constants;

import Utils.PropertyLoader;

public class FrameworkConstants {

    public static Long WAIT_PAGE_LOADED = Long.parseLong(PropertyLoader.getProperty("WAIT_PAGE_LOADED"));
    public static String ACTIVE_PAGE_LOADED = PropertyLoader.getProperty("ACTIVE_PAGE_LOADED");
    public static int WAIT_SLEEP_STEP = Integer.parseInt(PropertyLoader.getProperty("WAIT_SLEEP_STEP"));
    public static int EXPLICIT_WAIT = Integer.parseInt(PropertyLoader.getProperty("EXPLICIT_WAIT"));
    public static boolean HEADLESS = Boolean.valueOf(PropertyLoader.getProperty("HEADLESS"));
    public static int IMPLICIT_WAIT = Integer.parseInt(PropertyLoader.getProperty("IMPLICIT_WAIT"));
}
