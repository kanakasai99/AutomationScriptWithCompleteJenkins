package utils;

import org.apache.log4j.*;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LogInitializer {

    public static void initializeLogger() {

        PropertyConfigurator.configure("C:/Users/Sai/AutpmationForEverything/src/test/resources/log4j.properties");

        String logDir = "C:/Users/Sai/AutpmationForEverything/logs/";

        // Create logs folder if not exists
        File directory = new File(logDir);
        if (!directory.exists()) {
            directory.mkdirs();
        }

        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());

        String logFileName = logDir + "log_" + timestamp + ".log";

        try {

            PatternLayout layout = new PatternLayout(
                    "%d{yyyy-MM-dd HH:mm:ss} %-5p %c{1}:%L - %m%n"
            );

            FileAppender fileAppender = new FileAppender();

            fileAppender.setName("dynamicFileAppender");
            fileAppender.setFile(logFileName);
            fileAppender.setLayout(layout);
            fileAppender.setAppend(true);
            fileAppender.activateOptions();

            Logger rootLogger = Logger.getRootLogger();

            rootLogger.addAppender(fileAppender);

            // Reduce unnecessary framework logs
            Logger.getLogger("freemarker").setLevel(Level.ERROR);
            Logger.getLogger("com.aventstack").setLevel(Level.ERROR);
            Logger.getLogger("org.apache").setLevel(Level.WARN);

            System.out.println("✅ Logs will be written to: " + logFileName);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}