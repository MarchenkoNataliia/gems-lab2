package ua.lab.gems;

import java.nio.file.Path;

/** Шляхи до файлів даних (Maven і VS Code запускають тести з кореня проєкту). */
final class TestData {

    static final Path XML = Path.of("data", "gems.xml");
    static final Path XSD = Path.of("data", "gems.xsd");
    static final Path XSL = Path.of("data", "gems.xsl");

    private TestData() {
    }
}