package ua.lab.gems;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import ua.lab.gems.model.Gem;
import ua.lab.gems.model.Preciousness;
import ua.lab.gems.parser.GemBuilder;

class GemBuilderTest {

    private GemBuilder filledBuilder() {
        GemBuilder b = new GemBuilder().id("g1");
        b.setField("Name", " Рубін ");
        b.setField("Preciousness", "дорогоцінний");
        b.setField("Origin", "М'янма");
        b.setField("Color", "червоний");
        b.setField("Transparency", "80");
        b.setField("Faces", "10");
        b.setField("Value", "3.10");
        return b;
    }

    @Test
    void buildsGemFromFields() {
        Gem gem = filledBuilder().build();
        assertEquals("Рубін", gem.name());
        assertEquals(Preciousness.PRECIOUS, gem.preciousness());
        assertEquals("М'янма", gem.origin());
        assertEquals("червоний", gem.visualParameters().color());
        assertEquals(80, gem.visualParameters().transparency());
        assertEquals(10, gem.visualParameters().faces());
        assertEquals(3.10, gem.value(), 0.0001);
    }

    @Test
    void unknownTagIsIgnored() {
        GemBuilder b = new GemBuilder();
        assertFalse(b.setField("VisualParameters", "\n   "));
        assertTrue(b.setField("Name", "Топаз"));
    }

    @Test
    void buildWithoutRequiredFieldFails() {
        assertThrows(NullPointerException.class, () -> new GemBuilder().id("g1").build());
    }

    @Test
    void badNumberFails() {
        assertThrows(NumberFormatException.class, () -> new GemBuilder().setField("Faces", "abc"));
    }
}