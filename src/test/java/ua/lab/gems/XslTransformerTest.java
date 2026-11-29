package ua.lab.gems;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;

import javax.xml.parsers.DocumentBuilderFactory;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

class XslTransformerTest {

    @Test
    void groupsGemsByPreciousness(@TempDir Path dir) throws Exception {
        Path output = dir.resolve("result.xml");
        new XslTransformer().transform(TestData.XML, TestData.XSL, output);

        Document doc;
        try (InputStream in = Files.newInputStream(output)) {
            doc = DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(in);
        }
        Element root = doc.getDocumentElement();
        assertEquals("Gems", root.getTagName());
        assertEquals(1, root.getElementsByTagName("Precious").getLength());
        assertEquals(1, root.getElementsByTagName("SemiPrecious").getLength());

        Element precious = (Element) root.getElementsByTagName("Precious").item(0);
        Element semi = (Element) root.getElementsByTagName("SemiPrecious").item(0);
        assertEquals(4, precious.getElementsByTagName("Gem").getLength());
        assertEquals(4, semi.getElementsByTagName("Gem").getLength());
    }

    @Test
    void keepsUkrainianTextInOutput(@TempDir Path dir) throws Exception {
        Path output = dir.resolve("result.xml");
        new XslTransformer().transform(TestData.XML, TestData.XSL, output);
        String text = Files.readString(output); // UTF-8 за замовчуванням
        assertEquals(true, text.contains("Діамант"));
        assertEquals(true, text.contains("напівдорогоцінний"));
    }
}