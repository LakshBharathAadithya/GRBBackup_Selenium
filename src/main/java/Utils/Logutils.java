package Utils;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.ThreadContext;


public class Logutils{

    private static final Logger logger = LogManager.getLogger();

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
        getCurrentLog().info( message);
    }

    public static void info(Object message, Throwable t) {
        getCurrentLog().info( message, t);
    }

    public static void error(Object message) {
        getCurrentLog().info(getClassInfo() + message);
    }

    public static void error(Object message, Throwable t) {
        getCurrentLog().error(getClassInfo() + message, t);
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
        info("**********************************************************************");
        info("\t\t\t--  "+testCaseName.toUpperCase()+" - STARTED  --");
        info("**********************************************************************");
    }

    public static void endTestCase(String testCaseName, String status) {
        info("*****************************************************************************************");;
        info("\t\t\t--  "+testCaseName.toUpperCase()+" - "+status+"  --");
        info("*****************************************************************************************");
    }
}
