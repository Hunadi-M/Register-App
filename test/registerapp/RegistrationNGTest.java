/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/EmptyTestNGTest.java to edit this template
 */
package registerapp;

import org.testng.Assert;
import static org.testng.Assert.*;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

/**
 *
 * @author RC_Student_lab
 */
public class RegistrationNGTest {
    
    public class RegistrationTest {
    private Registration registration;
    
    @BeforeMethod
    public void setUp() {
        registration = new Registration();
    }
    
    // Test cases for checkUsername method
    @Test
    public void testUsernameCorrectlyFormatted() {
        String username = "kyl_1";
        boolean result = registration.checkUsername(username);
        Assert.assertTrue(result, "Username should be correctly formatted");
    }
    
    @Test
    public void testUsernameWithoutUnderscore() {
        String username = "kyle1";
        boolean result = registration.checkUsername(username);
        Assert.assertFalse(result, "Username without underscore should fail");
    }
    
    @Test
    public void testUsernameTooLong() {
        String username = "kyle_longer";
        boolean result = registration.checkUsername(username);
        Assert.assertFalse(result, "Username longer than 5 characters should fail");
    }
    
    @Test
    public void testUsernameIncorrectFormat() {
        String username = "kyle!!!!!!!";
        boolean result = registration.checkUsername(username);
        Assert.assertFalse(result, "Username with incorrect format should return false");
    }
    
    // Test cases for checkPasswordComplexity method
    @Test
    public void testPasswordMeetsComplexity() {
        String password = "Ch&&se@ke99!";
        boolean result = registration.checkPasswordComplexity(password);
        Assert.assertTrue(result, "Password meeting complexity should return true");
    }
    
    @Test
    public void testPasswordTooShort() {
        String password = "Pass1!";
        boolean result = registration.checkPasswordComplexity(password);
        Assert.assertFalse(result, "Password shorter than 8 characters should fail");
    }
    
    @Test
    public void testPasswordNoCapital() {
        String password = "password1!";
        boolean result = registration.checkPasswordComplexity(password);
        Assert.assertFalse(result, "Password without capital letter should fail");
    }
    
    @Test
    public void testPasswordNoNumber() {
        String password = "Password!";
        boolean result = registration.checkPasswordComplexity(password);
        Assert.assertFalse(result, "Password without number should fail");
    }
    
    @Test
    public void testPasswordNoSpecialChar() {
        String password = "Password1";
        boolean result = registration.checkPasswordComplexity(password);
        Assert.assertFalse(result, "Password without special character should fail");
    }
    
    @Test
    public void testPasswordSimpleFails() {
        String password = "password";
        boolean result = registration.checkPasswordComplexity(password);
        Assert.assertFalse(result, "Simple password should fail complexity check");
    }
    
    // Test cases for checkCellNumber method
    @Test
    public void testCellNumberCorrectlyFormatted() {
        String cellNumber = "+27838968976";
        boolean result = registration.checkCellNumber(cellNumber);
        Assert.assertTrue(result, "Correctly formatted cell number should return true");
    }
    
    @Test
    public void testCellNumberIncorrectFormat() {
        String cellNumber = "08966553";
        boolean result = registration.checkCellNumber(cellNumber);
        Assert.assertFalse(result, "Incorrectly formatted cell number should return false");
    }
    
    @Test
    public void testCellNumberWrongLength() {
        String cellNumber = "+2783123456"; // Too short
        boolean result = registration.checkCellNumber(cellNumber);
        Assert.assertFalse(result, "Cell number with wrong length should return false");
    }
    
    @Test
    public void testCellNumberWrongCountryCode() {
        String cellNumber = "+258312345678"; // Mozambique code
        boolean result = registration.checkCellNumber(cellNumber);
        Assert.assertFalse(result, "Cell number with wrong country code should return false");
    }
    
    @Test
    public void testCellNumberNonNumeric() {
        String cellNumber = "+27abc123456";
        boolean result = registration.checkCellNumber(cellNumber);
        Assert.assertFalse(result, "Cell number with non-numeric characters should return false");
    }
}
    
}
