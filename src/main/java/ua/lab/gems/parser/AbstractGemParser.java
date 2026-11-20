package ua.lab.gems.parser;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import ua.lab.gems.model.Gem;
import ua.lab.gems.util.AppLogger;

/**
 * Спільна частина парсерів: відкриття файлу, логування, обробка помилок.
 * Файл читається як потік байтів, тому кодування береться з XML-декларації (UTF-8).
 */
public abstract class AbstractGemParser implements GemParser {

    protected final Logger log = AppLogger.get(getClass());

    @Override
    public List<Gem> parse(Path xmlFile) throws GemParseException {
        log.info(() -> "Починаю розбір файлу " + xmlFile);
        try (InputStream in = Files.newInputStream(xmlFile)) {
            List<Gem> gems = doParse(in);
            log.info(() -> "Розібрано каменів: " + gems.size());
            return gems;
        } catch (Exception e) {
            log.log(Level.SEVERE, "Помилка розбору " + xmlFile, e);
            throw new GemParseException("Не вдалося розібрати " + xmlFile + ": " + e.getMessage(), e);
        }
    }

    protected abstract List<Gem> doParse(InputStream in) throws Exception;
}