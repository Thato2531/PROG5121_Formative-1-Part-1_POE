/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TestClasses;

import poe.Login;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class LoginTest {

    Login login = new Login();

    //  Username Tests
    @Test
    public void testCheckUserName_Correct() {
        assertTrue(login.checkUserName("ab_cd"));
    }

    @Test
    public void testCheckUserName_Incorrect() {
        assertFalse(login.checkUserName("abcdef"));
    }

    //  Password Tests
    @Test
    public void testPasswordComplexity_Correct() {
        assertTrue(login.checkPasswordComplexity("Ch@tApp1"));
    }

    @Test
    public void testPasswordComplexity_Incorrect() {
        assertFalse(login.checkPasswordComplexity("password"));
    }

    //  Cell Phone Tests
    @Test
    public void testCellPhone_Correct() {
        assertTrue(login.checkCellPhoneNumber("+27838968976"));
    }

    @Test
    public void testCellPhone_Incorrect() {
        assertFalse(login.checkCellPhoneNumber("0838968976"));
    }

    //  Register User Test
    @Test
    public void testRegisterUser_Success() {
        String result = login.registerUser("ab_cd", "Ch@tApp1", "+27838968976");
        assertEquals("User successfully registered.", result);
    }

    //  Login Test
    @Test
    public void testLoginUser_Success() {
        login.registerUser("ab_cd", "Ch@tApp1", "+27838968976");
        assertTrue(login.loginUser("ab_cd", "Ch@tApp1"));
    }

    //  Login Fail Test
    @Test
    public void testLoginUser_Fail() {
        login.registerUser("ab_cd", "Ch@tApp1", "+27838968976");
        assertFalse(login.loginUser("wrong", "wrong"));
    }

    //  Return Login Status
    @Test
    public void testReturnLoginStatus_Success() {
        String message = login.returnLoginStatus(true, "Thato", "Monareng");
        assertEquals("Welcome Thato, Monareng it is great to see you again.", message);
    }

    @Test
    public void testReturnLoginStatus_Fail() {
        String message = login.returnLoginStatus(false, "Thato", "Monareng");
        assertEquals("Username or password incorrect, please try again.", message);
    }
}
