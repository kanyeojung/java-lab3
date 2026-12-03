package org.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class FilterTest {
    private static final String TEXT = "Мама мыла раму";

    @Test
    void beginFilterChecksOnlyStart() {
        Filter startsWithMama = new BeginStringFilter("Мама");
        Filter startsWithWashed = new BeginStringFilter("мыла");

        assertTrue(startsWithMama.apply(TEXT));
        assertFalse(startsWithWashed.apply(TEXT));
    }

    @Test
    void endFilterChecksOnlyEnd() {
        Filter endsWithFrame = new EndStringFilter("раму");
        Filter endsWithMama = new EndStringFilter("Мама");

        assertTrue(endsWithFrame.apply(TEXT));
        assertFalse(endsWithMama.apply(TEXT));
    }

    @Test
    void containsFilterFindsPatternInAnyPosition() {
        assertTrue(new ContainsStringFilter("Мама").apply(TEXT));
        assertTrue(new ContainsStringFilter("мыла").apply(TEXT));
        assertTrue(new ContainsStringFilter("раму").apply(TEXT));
        assertFalse(new ContainsStringFilter("окно").apply(TEXT));
    }

    @Test
    void allFiltersAcceptExactMatch() {
        assertTrue(new BeginStringFilter(TEXT).apply(TEXT));
        assertTrue(new EndStringFilter(TEXT).apply(TEXT));
        assertTrue(new ContainsStringFilter(TEXT).apply(TEXT));
    }

    @Test
    void allFiltersAreCaseSensitive() {
        assertFalse(new BeginStringFilter("мама").apply(TEXT));
        assertFalse(new EndStringFilter("РАМУ").apply(TEXT));
        assertFalse(new ContainsStringFilter("МЫЛА").apply(TEXT));
    }

    @Test
    void emptyPatternMatchesAnyString() {
        Filter begin = new BeginStringFilter("");
        Filter end = new EndStringFilter("");
        Filter contains = new ContainsStringFilter("");

        assertTrue(begin.apply(TEXT));
        assertTrue(end.apply(TEXT));
        assertTrue(contains.apply(TEXT));

        assertTrue(begin.apply(""));
        assertTrue(end.apply(""));
        assertTrue(contains.apply(""));
    }

    @Test
    void emptyStringDoesNotMatchNonEmptyPattern() {
        assertFalse(new BeginStringFilter("Рис").apply(""));
        assertFalse(new EndStringFilter("Рис").apply(""));
        assertFalse(new ContainsStringFilter("Рис").apply(""));
    }
}