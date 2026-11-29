package ua.lab.gems;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

class XmlValidatorTest {

    private final XmlValidator validator = new XmlValidator();

    @Test
    void validFileIsAccepted() {
        assertTrue(validator.isValid(TestData.XML, TestData.XSD));
    }

    /** Змінює файл gems.xml (з UTF-8) і перевіряє, що валідатор його відхиляє. */
    private boolean validatesAfterReplace(Path dir, String from, String to) throws IOException {
        String content = Files.readString(TestData.XML, StandardCharsets.UTF_8).replace(from, to);
        Path changed = dir.resolve("changed.xml");
        Files.writeString(changed, content, StandardCharsets.UTF_8);
        return validator.isValid(changed, TestData.XSD);
    }

    @Test
    void transparencyAboveLimitIsRejected(@TempDir Path dir) throws IOException {
        assertFalse(validatesAfterReplace(dir, "<Transparency>95", "<Transparency>150"));
    }

    @Test
    void facesBelowLimitIsRejected(@TempDir Path dir) throws IOException {
        assertFalse(validatesAfterReplace(dir, "<Faces>12", "<Faces>3"));
    }

    @Test
    void unknownPreciousnessIsRejected(@TempDir Path dir) throws IOException {
        assertFalse(validatesAfterReplace(dir, "<Preciousness>дорогоцінний</Preciousness>",
                "<Preciousness>звичайний</Preciousness>"));
    }

    @Test
    void duplicateIdIsRejected(@TempDir Path dir) throws IOException {
        assertFalse(validatesAfterReplace(dir, "id=\"g2\"", "id=\"g1\""));
    }

    @Test
    void missingIdIsRejected(@TempDir Path dir) throws IOException {
        assertFalse(validatesAfterReplace(dir, " id=\"g1\"", ""));
    }

    @Test
    void missingFileIsRejected() {
        assertFalse(validator.isValid(Path.of("data", "nope.xml"), TestData.XSD));
    }
}