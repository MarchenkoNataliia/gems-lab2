package ua.lab.gems.util;

import java.util.List;

/** Назви тегів та атрибутів XML в одному місці (щоб не дублювати рядки в парсерах). */
public final class XmlTags {

    public static final String GEMS = "Gems";
    public static final String GEM = "Gem";
    public static final String ID = "id";
    public static final String NAME = "Name";
    public static final String PRECIOUSNESS = "Preciousness";
    public static final String ORIGIN = "Origin";
    public static final String VISUAL_PARAMETERS = "VisualParameters";
    public static final String COLOR = "Color";
    public static final String TRANSPARENCY = "Transparency";
    public static final String FACES = "Faces";
    public static final String VALUE = "Value";

    /** Теги, які містять текст (використовує DOM-парсер). */
    public static final List<String> LEAF_TAGS =
            List.of(NAME, PRECIOUSNESS, ORIGIN, COLOR, TRANSPARENCY, FACES, VALUE);

    private XmlTags() {
    }
}