package ua.lab.gems;

import java.text.Collator;
import java.util.Comparator;
import java.util.Locale;

import ua.lab.gems.model.Gem;

/** Набір компараторів для сортування каменів. */
public final class GemComparators {

    private static final Collator UKRAINIAN = Collator.getInstance(Locale.forLanguageTag("uk-UA"));

    /** За вагою (каратами), від меншої до більшої. */
    public static final Comparator<Gem> BY_VALUE = Comparator.comparingDouble(Gem::value);

    /** За вагою, від більшої до меншої. */
    public static final Comparator<Gem> BY_VALUE_DESC = BY_VALUE.reversed();

    /** За назвою — за правилами українського алфавіту. */
    public static final Comparator<Gem> BY_NAME = Comparator.comparing(Gem::name, UKRAINIAN);

    /** За місцем видобутку, а при однаковому — за вагою. */
    public static final Comparator<Gem> BY_ORIGIN_THEN_VALUE =
            Comparator.comparing(Gem::origin, UKRAINIAN).thenComparing(BY_VALUE);

    /** За прозорістю, від найпрозорішого. */
    public static final Comparator<Gem> BY_TRANSPARENCY_DESC =
            Comparator.comparingInt((Gem g) -> g.visualParameters().transparency()).reversed();

    private GemComparators() {
    }
}