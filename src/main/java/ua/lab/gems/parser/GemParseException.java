package ua.lab.gems.parser;

/** Помилка розбору XML-файлу. */
public class GemParseException extends Exception {

    public GemParseException(String message, Throwable cause) {
        super(message, cause);
    }
}