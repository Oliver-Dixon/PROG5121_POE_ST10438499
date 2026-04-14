import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class chatAppTest {

    // ==================== assertEquals TESTS ====================
    
    // Test: Username is correctly formatted
    // Test Data: "kyl_1"
    @Test
    public void testUsernameCorrectlyFormatted() {
        String result = chatApp.returnUsernameMessage("kyl_1");
        assertEquals("Username successfully captured.", result);
    }
    
    // Test: Username is incorrectly formatted
    // Test Data: "kyle!!!!!!!"
    @Test
    public void testUsernameIncorrectlyFormatted() {
        String result = chatApp.returnUsernameMessage("kyle!!!!!!!");
        assertEquals("Username is not correctly formatted, please ensure that your username contains "
                + "an underscore and is no more than five characters in length.", result);
    }
    
    // Test: Password meets complexity requirements
    // Test Data: "Ch&&sec@ke99!"
    @Test
    public void testPasswordMeetsComplexity() {
        String result = chatApp.returnPasswordMessage("Ch&&sec@ke99!");
        assertEquals("Password successfully captured.", result);
    }
    
    // Test: Password does not meet complexity requirements
    // Test Data: "password"
    @Test
    public void testPasswordDoesNotMeetComplexity() {
        String result = chatApp.returnPasswordMessage("password");
        assertEquals("Password is not correctly formatted, please ensure that the password contains "
                + "at least eight characters, a capital letter, a number, and a special character.", result);
    }
    
    // Test: Cell phone number is correctly formatted
    // Test Data: "+27838968976"
    @Test
    public void testCellPhoneCorrectlyFormatted() {
        String result = chatApp.returnCellPhoneMessage("+27838968976");
        assertEquals("Cell number successfully captured.", result);
    }
    
    // Test: Cell phone number is incorrectly formatted
    // Test Data: "08966553"
    @Test
    public void testCellPhoneIncorrectlyFormatted() {
        String result = chatApp.returnCellPhoneMessage("08966553");
        assertEquals("Cell number is incorrectly formatted or does not contain an international code, "
                + "please correct the number and try again.", result);
    }
    
    // Test: Login successful welcome message
    @Test
    public void testLoginSuccessMessage() {
        String result = chatApp.logIn(true, "Kyle", "Smith");
        assertEquals("Welcome Kyle, Smith it is great to see you again.", result);
    }
    
    // Test: Login failed error message
    @Test
    public void testLoginFailedMessage() {
        String result = chatApp.logIn(false, "Kyle", "Smith");
        assertEquals("Username or password incorrect, please try again.", result);
    }
    
    // ==================== assertTrue / assertFalse TESTS ====================
    
    // Test: Login Successful - should return True
    @Test
    public void testLoginSuccessful() {
        boolean result = chatApp.loginUser("kyl_1", "Ch&&sec@ke99!", "kyl_1", "Ch&&sec@ke99!");
        assertTrue(result);
    }
    
    // Test: Login Failed - should return False
    @Test
    public void testLoginFailed() {
        boolean result = chatApp.loginUser("kyl_1", "Ch&&sec@ke99!", "wrong", "wrong");
        assertFalse(result);
    }
    
    // Test: Username correctly formatted - should return True
    @Test
    public void testCheckUserNameTrue() {
        boolean result = chatApp.checkUserName("kyl_1");
        assertTrue(result);
    }
    
    // Test: Username incorrectly formatted - should return False
    @Test
    public void testCheckUserNameFalse() {
        boolean result = chatApp.checkUserName("kyle!!!!!!!");
        assertFalse(result);
    }
    
    // Test: Password meets complexity - should return True
    @Test
    public void testCheckPasswordTrue() {
        boolean result = chatApp.checkPassword("Ch&&sec@ke99!");
        assertTrue(result);
    }
    
    // Test: Password does not meet complexity - should return False
    @Test
    public void testCheckPasswordFalse() {
        boolean result = chatApp.checkPassword("password");
        assertFalse(result);
    }
    
    // Test: Cell phone correctly formatted - should return True
    @Test
    public void testCheckCellPhoneTrue() {
        boolean result = chatApp.checkCellPhoneNumber("+27838968976");
        assertTrue(result);
    }
    
    // Test: Cell phone incorrectly formatted - should return False
    @Test
    public void testCheckCellPhoneFalse() {
        boolean result = chatApp.checkCellPhoneNumber("08966553");
        assertFalse(result);
    }
}