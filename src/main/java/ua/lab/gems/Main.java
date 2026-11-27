package ua.lab.gems;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

import javax.xml.transform.TransformerException;

import ua.lab.gems.model.Gem;
import ua.lab.gems.parser.DomGemParser;
import ua.lab.gems.parser.GemParseException;
import ua.lab.gems.parser.GemParser;
import ua.lab.gems.parser.SaxGemParser;
import ua.lab.gems.parser.StaxGemParser;
import ua.lab.gems.util.AppLogger;

public final class Main {

    private static final Logger LOG = AppLogger.get(Main.class);

    private Main() {
    }

    public static void main(String[] args) {
        Path dataDir = Path.of(args.length > 0 ? args[0] : "data");
        Path xml = dataDir.resolve("gems.xml");
        Path xsd = dataDir.resolve("gems.xsd");
        Path xsl = dataDir.resolve("gems.xsl");
        Path output = Path.of("output", "gems_grouped.xml");

        try {
            // 1. Валідація XML за XSD
            if (!new XmlValidator().isValid(xml, xsd)) {
                LOG.severe("XML не пройшов валідацію — роботу зупинено");
                return;
            }

            // 2. Розбір трьома парсерами + сортування Comparator'ом
            List<GemParser> parsers = List.of(new SaxGemParser(), new DomGemParser(), new StaxGemParser());
            for (GemParser parser : parsers) {
                List<Gem> gems = new ArrayList<>(parser.parse(xml));
                printSorted(parser.getClass().getSimpleName() + " — за вагою (зростання)", gems, GemComparators.BY_VALUE);
            }
            List<Gem> gems = new ArrayList<>(new DomGemParser().parse(xml));
            printSorted("За назвою (алфавіт)", gems, GemComparators.BY_NAME);

            // 3. XSL-перетворення
            new XslTransformer().transform(xml, xsl, output);
            LOG.info("Готово!");
        } catch (GemParseException | TransformerException | IOException e) {
            LOG.log(Level.SEVERE, "Програма завершилась з помилкою", e);
        }
    }

    private static void printSorted(String title, List<Gem> gems, Comparator<Gem> comparator) {
        gems.sort(comparator);
        System.out.println();
        System.out.println("=== " + title + " ===");
        gems.forEach(System.out::println);
    }
}