package lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class StringUtilsTest {

    @Test
    void reverse_emptyString_returnsEmptyString() {
        assertEquals("", StringUtils.reverse(""));
    }

    @Test
    void reverse_singleCharacter_returnsSameCharacter() {
        assertEquals("a", StringUtils.reverse("a"));
    }

    @Test
    void reverse_asciiText_returnsCharactersInReverseOrder() {
        assertEquals("olleh", StringUtils.reverse("hello"));
    }

    @Test
    void reverse_unicodeText_returnsCharactersInReverseOrder() {
        assertEquals("ном", StringUtils.reverse("мон"));
    }

    @Test
    void reverse_null_returnsNull() {
        assertNull(StringUtils.reverse(null));
    }
}
