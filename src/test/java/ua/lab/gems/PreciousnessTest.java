package ua.lab.gems;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

import ua.lab.gems.model.Preciousness;

class PreciousnessTest {

    @Test
    void parsesUkrainianValues() {
        assertEquals(Preciousness.PRECIOUS, Preciousness.fromXml("дорогоцінний"));
        assertEquals(Preciousness.SEMI_PRECIOUS, Preciousness.fromXml("  напівдорогоцінний "));
    }

    @Test
    void unknownValueThrows() {
        assertThrows(IllegalArgumentException.class, () -> Preciousness.fromXml("звичайний"));
        assertThrows(IllegalArgumentException.class, () -> Preciousness.fromXml(null));
    }
}