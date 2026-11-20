package ua.lab.gems.parser;

import java.nio.file.Path;
import java.util.List;

import ua.lab.gems.model.Gem;

/** Спільний інтерфейс для SAX, DOM та StAX парсерів. */
public interface GemParser {

    List<Gem> parse(Path xmlFile) throws GemParseException;
}