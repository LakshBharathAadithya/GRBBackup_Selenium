package Utils;

import org.apache.logging.log4j.*;


public class Logutils{

    private static final Logger logger = LogManager.getLogger();
    private static final Marker BANNER_MARKER = MarkerManager.getMarker("BANNER");


    public static Logger getCurrentLog() {
        return logger;
    }

    public static String getClassInfo() {
        String callInfo;
        String className = Thread.currentThread().getStackTrace()[3].getClassName();
        String methodName = Thread.currentThread().getStackTrace()[3].getMethodName();
        int lineNumber = Thread.currentThread().getStackTrace()[3].getLineNumber();
        callInfo = className + "." + methodName + ":" + lineNumber+ " - ";
        return callInfo;
    }

    public static void info(Object message) {
        logger.info( message);
    }

    public static void bannerInfo(Object message) {
        getCurrentLog().info(BANNER_MARKER, message);
    }

    public static void info(Object message, Throwable t) {
        logger.info( message, t);
    }

    public static void error(Object message) {
        logger.info(getClassInfo() + message);
    }

    public static void error(Object message, Throwable t) {
        logger.error(getClassInfo() + message, t);
    }

    public static void debug(Object message) {
        getCurrentLog().info(getClassInfo() + message);
    }

    public static void debug(Object message, Throwable t) {
        getCurrentLog().info(getClassInfo() + message, t);
    }

    public static void trace(Object message) {
        getCurrentLog().info(getClassInfo() + message);
    }

    public static void trace(Object message, Throwable t) {
        getCurrentLog().info(getClassInfo() + message, t);
    }

    public static synchronized void startTestCase(String testCaseName) {
        testCaseName = testCaseName.replaceAll("[^a-zA-Z0-9]",
                "_").replaceAll("_+","_");
        ThreadContext.put("logFilename", testCaseName);
        bannerInfo("*****************************************************************************************");
        bannerInfo("\t\t\t--  "+testCaseName.toUpperCase()+" - STARTED  --");
        bannerInfo("*****************************************************************************************");
    }

    public static void endTestCase(String testCaseName, String status) {
        bannerInfo("*****************************************************************************************");
        bannerInfo("\t\t\t--  "+testCaseName.toUpperCase()+" - "+status+"  --");
        bannerInfo("*****************************************************************************************");
    }
}
