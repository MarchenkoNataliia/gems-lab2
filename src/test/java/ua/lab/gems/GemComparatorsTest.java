package ua.lab.gems;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ua.lab.gems.model.Gem;
import ua.lab.gems.parser.GemParseException;
import ua.lab.gems.parser.SaxGemParser;

class GemComparatorsTest {

    private List<Gem> gems;

    @BeforeEach
    void load() throws GemParseException {
        gems = new ArrayList<>(new SaxGemParser().parse(TestData.XML));
    }

    private List<String> sortedNames(java.util.Comparator<Gem> comparator) {
        gems.sort(comparator);
        return gems.stream().map(Gem::name).toList();
    }

    @Test
    void sortsByValueAscending() {
        List<String> names = sortedNames(GemComparators.BY_VALUE);
        assertEquals("Смарагд", names.get(0));
        assertEquals("Бірюза", names.get(names.size() - 1));
    }

    @Test
    void sortsByValueDescending() {
        List<String> names = sortedNames(GemComparators.BY_VALUE_DESC);
        assertEquals("Бірюза", names.get(0));
        assertEquals("Смарагд", names.get(names.size() - 1));
    }

    @Test
    void sortsByNameUsingUkrainianAlphabet() {
        List<String> names = sortedNames(GemComparators.BY_NAME);
        assertEquals(List.of("Аметист", "Бірюза", "Гранат", "Діамант", "Рубін", "Сапфір", "Смарагд", "Топаз"), names);
    }

    @Test
    void sortsByTransparencyDescending() {
        assertEquals("Діамант", sortedNames(GemComparators.BY_TRANSPARENCY_DESC).get(0));
    }

    @Test
    void sortsByOriginThenValue() {
        assertEquals("Бразилія", gemsSortedByOrigin().get(0).origin());
    }

    private List<Gem> gemsSortedByOrigin() {
        gems.sort(GemComparators.BY_ORIGIN_THEN_VALUE);
        return gems;
    }
}