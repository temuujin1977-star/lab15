package lab;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class StringUtilsCoreTest {

    @Test
    void isBlank_returnsTrueForNullEmptyAndWhitespace() {
        assertTrue(StringUtils.isBlank(null));
        assertTrue(StringUtils.isBlank(""));
        assertTrue(StringUtils.isBlank("   "));
    }

    @Test
    void isBlank_returnsFalseForText() {
        assertFalse(StringUtils.isBlank("lab15"));
    }

    @Test
    void capitalize_returnsOriginalValueForBlankInput() {
        assertNull(StringUtils.capitalize(null));
        assertEquals("", StringUtils.capitalize(""));
        assertEquals("   ", StringUtils.capitalize("   "));
    }

    @Test
    void capitalize_uppercasesFirstCharacterOnly() {
        assertEquals("Lab", StringUtils.capitalize("lab"));
        assertEquals("Lab", StringUtils.capitalize("Lab"));
    }
}
