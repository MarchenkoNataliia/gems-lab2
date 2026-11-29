package ua.lab.gems;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.stream.Stream;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import ua.lab.gems.model.Gem;
import ua.lab.gems.model.Preciousness;
import ua.lab.gems.parser.DomGemParser;
import ua.lab.gems.parser.GemParseException;
import ua.lab.gems.parser.GemParser;
import ua.lab.gems.parser.SaxGemParser;
import ua.lab.gems.parser.StaxGemParser;

class GemParsersTest {

    static Stream<GemParser> parsers() {
        return Stream.of(new SaxGemParser(), new DomGemParser(), new StaxGemParser());
    }

    @ParameterizedTest
    @MethodSource("parsers")
    void parsesAllGemsWithUkrainianText(GemParser parser) throws GemParseException {
        List<Gem> gems = parser.parse(TestData.XML);

        assertEquals(8, gems.size());
        Gem first = gems.get(0);
        assertEquals("g1", first.id());
        assertEquals("Діамант", first.name());
        assertEquals(Preciousness.PRECIOUS, first.preciousness());
        assertEquals("ПАР", first.origin());
        assertEquals("безбарвний", first.visualParameters().color());
        assertEquals(95, first.visualParameters().transparency());
        assertEquals(12, first.visualParameters().faces());
        assertEquals(2.5, first.value(), 0.0001);
    }

    @Test
    void allParsersGiveSameResult() throws GemParseException {
        List<Gem> sax = new SaxGemParser().parse(TestData.XML);
        assertEquals(sax, new DomGemParser().parse(TestData.XML));
        assertEquals(sax, new StaxGemParser().parse(TestData.XML));
    }

    @ParameterizedTest
    @MethodSource("parsers")
    void missingFileThrows(GemParser parser) {
        assertThrows(GemParseException.class, () -> parser.parse(Path.of("data", "nope.xml")));
    }

    @ParameterizedTest
    @MethodSource("parsers")
    void brokenXmlThrows(GemParser parser, @TempDir Path dir) throws IOException {
        Path broken = dir.resolve("broken.xml");
        Files.writeString(broken, "<Gems><Gem id=\"g1\"></Gems>", StandardCharsets.UTF_8);
        assertThrows(GemParseException.class, () -> parser.parse(broken));
    }
}