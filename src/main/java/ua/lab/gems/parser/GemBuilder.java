package ua.lab.gems.parser;

import java.util.Objects;

import ua.lab.gems.model.Gem;
import ua.lab.gems.model.Preciousness;
import ua.lab.gems.model.VisualParameters;
import ua.lab.gems.util.XmlTags;

/**
 * Збирає об'єкт Gem з окремих полів. Його використовують усі три парсери,
 * тому логіка перетворення тексту на типи написана лише один раз.
 */
public class GemBuilder {

    private String id;
    private String name;
    private Preciousness preciousness;
    private String origin;
    private String color;
    private int transparency;
    private int faces;
    private double value;

    public GemBuilder id(String id) {
        this.id = id;
        return this;
    }

    /**
     * Записує значення поля за назвою тегу.
     *
     * @return true, якщо тег відомий; false — якщо це службовий тег (Gem, VisualParameters тощо)
     */
    public boolean setField(String tag, String text) {
        String trimmed = text == null ? "" : text.trim();
        switch (tag) {
            case XmlTags.NAME -> name = trimmed;
            case XmlTags.PRECIOUSNESS -> preciousness = Preciousness.fromXml(trimmed);
            case XmlTags.ORIGIN -> origin = trimmed;
            case XmlTags.COLOR -> color = trimmed;
            case XmlTags.TRANSPARENCY -> transparency = Integer.parseInt(trimmed);
            case XmlTags.FACES -> faces = Integer.parseInt(trimmed);
            case XmlTags.VALUE -> value = Double.parseDouble(trimmed);
            default -> {
                return false;
            }
        }
        return true;
    }

    public Gem build() {
        Objects.requireNonNull(id, "У каменя немає атрибута id");
        Objects.requireNonNull(name, "У каменя " + id + " немає Name");
        Objects.requireNonNull(preciousness, "У каменя " + id + " немає Preciousness");
        Objects.requireNonNull(origin, "У каменя " + id + " немає Origin");
        return new Gem(id, name, preciousness, origin,
                new VisualParameters(color, transparency, faces), value);
    }
}