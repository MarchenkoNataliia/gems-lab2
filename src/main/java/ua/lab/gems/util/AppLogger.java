package ua.lab.gems.util;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.UnsupportedEncodingException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Date;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.Level;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.logging.StreamHandler;

/**
 * Єдине місце налаштування логування (java.util.logging).
 * Усе виводиться в UTF-8, тому українські літери не "ламаються" ні в консолі, ні у файлі logs/app.log.
 */
public final class AppLogger {

    private static final String BASE_PACKAGE = "ua.lab.gems";
    private static final String LOG_FILE = "logs/app.log";

    /** Тримаємо посилання, інакше LogManager може забути налаштування. */
    private static final Logger BASE_LOGGER = configure();

    private AppLogger() {
    }

    public static Logger get(Class<?> type) {
        return Logger.getLogger(type.getName());
    }

    private static Logger configure() {
        // Консоль у UTF-8 (потрібно робити до створення обробників)
        System.setOut(new PrintStream(new FileOutputStream(FileDescriptor.out), true, StandardCharsets.UTF_8));
        System.setErr(new PrintStream(new FileOutputStream(FileDescriptor.err), true, StandardCharsets.UTF_8));

        Logger logger = Logger.getLogger(BASE_PACKAGE);
        logger.setUseParentHandlers(false);
        logger.setLevel(Level.INFO);
        Formatter formatter = new CompactFormatter();

        try {
            logger.addHandler(new FlushingHandler(System.out, formatter));
        } catch (UnsupportedEncodingException e) {
            throw new IllegalStateException(e);
        }

        try {
            Files.createDirectories(Path.of("logs"));
            FileHandler fileHandler = new FileHandler(LOG_FILE, true);
            fileHandler.setEncoding("UTF-8");
            fileHandler.setFormatter(formatter);
            logger.addHandler(fileHandler);
        } catch (IOException | SecurityException e) {
            logger.warning("Не вдалося створити файл логів " + LOG_FILE + ": " + e.getMessage());
        }
        return logger;
    }

    /** Обробник, що пише в потік у UTF-8 і одразу робить flush. */
    private static final class FlushingHandler extends StreamHandler {
        FlushingHandler(OutputStream out, Formatter formatter) throws UnsupportedEncodingException {
            super(out, formatter);
            setEncoding("UTF-8");
            setLevel(Level.ALL);
        }

        @Override
        public synchronized void publish(LogRecord record) {
            super.publish(record);
            flush();
        }

        @Override
        public synchronized void close() {
            flush(); // не закриваємо System.out
        }
    }

    /** Формат: 12:30:01 [INFO] SaxGemParser - повідомлення. */
    private static final class CompactFormatter extends Formatter {
        @Override
        public String format(LogRecord record) {
            String loggerName = record.getLoggerName() == null ? "" : record.getLoggerName();
            String shortName = loggerName.substring(loggerName.lastIndexOf('.') + 1);
            StringBuilder sb = new StringBuilder(String.format("%tT [%s] %s - %s%n",
                    new Date(record.getMillis()), record.getLevel().getName(), shortName, formatMessage(record)));
            if (record.getThrown() != null) {
                StringWriter sw = new StringWriter();
                record.getThrown().printStackTrace(new PrintWriter(sw));
                sb.append(sw);
            }
            return sb.toString();
        }
    }
}