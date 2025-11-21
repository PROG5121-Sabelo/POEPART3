import org.junit.Test;
import static org.junit.Assert.*;

public class POEPART2Test {

    // LOGIN
    @Test
    public void testLoginCorrect() {
        assertTrue(POEPART2.login("admin", "password123"));
    }

    @Test
    public void testLoginIncorrect() {
        assertFalse(POEPART2.login("user", "pass"));
    }

    @Test
    public void testLoginNull() {
        assertFalse(POEPART2.login(null, null));
    }

    @Test
    public void testLoginEmpty() {
        assertFalse(POEPART2.login("", ""));
    }

    // RECIPIENT VALIDATION
    @Test
    public void testCheckRecipientValid() {
        assertEquals("+27831234567", POEPART2.CheckRecipient("+27831234567"));
    }

    @Test
    public void testCheckRecipientTooShort() {
        assertNull(POEPART2.CheckRecipient("+123"));
    }

    @Test
    public void testCheckRecipientNoPlus() {
        assertNull(POEPART2.CheckRecipient("27831234567"));
    }

    @Test
    public void testCheckRecipientInvalidChars() {
        assertNull(POEPART2.CheckRecipient("+2783ABCD567"));
    }

    @Test
    public void testCheckRecipientNullOrEmpty() {
        assertNull(POEPART2.CheckRecipient(null));
        assertNull(POEPART2.CheckRecipient(""));
    }

    // HASH CREATION
    @Test
    public void testCreateHashMultipleWords() {
        String hash = POEPART2.createHash(12345, 1, "Hello world");
        assertEquals("45:1:HELLOWORLD", hash);
    }

    @Test
    public void testCreateHashSingleWord() {
        String hash = POEPART2.createHash(54321, 2, "Hello");
        assertEquals("21:2:HELLO", hash);
    }

    @Test
    public void testCreateHashEmptyMessage() {
        String hash = POEPART2.createHash(11111, 3, "");
        assertEquals("11:3:", hash);
    }

    @Test
    public void testCreateHashNullMessage() {
        String hash = POEPART2.createHash(22222, 4, null);
        assertEquals("22:4:", hash);
    }

    @Test
    public void testCreateHashNegativeId() {
        String hash = POEPART2.createHash(-9876, 5, "Test message");
        assertEquals("24:5:TESTMESSAGE", hash);
    }
}
