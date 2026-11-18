package ua.lab.gems.model;

/** Коштовність каменя: дорогоцінний або напівдорогоцінний. */
public enum Preciousness {
    PRECIOUS("дорогоцінний"),
    SEMI_PRECIOUS("напівдорогоцінний");

    private final String xmlValue;

    Preciousness(String xmlValue) {
        this.xmlValue = xmlValue;
    }

    public String getXmlValue() {
        return xmlValue;
    }

    /** Перетворює текст із XML (наприклад, "дорогоцінний") на значення enum. */
    public static Preciousness fromXml(String text) {
        if (text == null) {
            throw new IllegalArgumentException("Значення Preciousness не задано");
        }
        String trimmed = text.trim();
        for (Preciousness p : values()) {
            if (p.xmlValue.equalsIgnoreCase(trimmed)) {
                return p;
            }
        }
        throw new IllegalArgumentException("Невідоме значення Preciousness: " + text);
    }
}