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
public class LoginTest {
    private Registration registration;
    private Login login;
    
    @BeforeMethod
    public void setUp() {
        registration = new Registration();
        login = new Login(registration);
    }
    
    // Test cases for checkUserDetails method
    @Test
    public void testLoginSuccessful() {
        // Set up registration data
        registration.name = "John";
        registration.surname = "Doe";
        registration.username = "joh_do";
        registration.password = "Pass123!";
        
        boolean result = login.checkUserDetails("joh_do", "Pass123!");
        Assert.assertTrue(result, "Correct login credentials should return true");
    }
    
    @Test
    public void testLoginFailedWrongUsername() {
        // Set up registration data
        registration.name = "John";
        registration.surname = "Doe";
        registration.username = "joh_do";
        registration.password = "Pass123!";
        
        boolean result = login.checkUserDetails("wrong_user", "Pass123!");
        Assert.assertFalse(result, "Wrong username should return false");
    }
    
    @Test
    public void testLoginFailedWrongPassword() {
        // Set up registration data
        registration.name = "John";
        registration.surname = "Doe";
        registration.username = "joh_do";
        registration.password = "Pass123!";
        
        boolean result = login.checkUserDetails("joh_do", "WrongPass!");
        Assert.assertFalse(result, "Wrong password should return false");
    }
    
    @Test
    public void testLoginFailedBothWrong() {
        // Set up registration data
        registration.name = "John";
        registration.surname = "Doe";
        registration.username = "joh_do";
        registration.password = "Pass123!";
        
        boolean result = login.checkUserDetails("wrong_user", "WrongPass!");
        Assert.assertFalse(result, "Both username and password wrong should return false");
    }
    
    @Test
    public void testLoginWithNullCredentials() {
        // Set up registration data
        registration.name = "John";
        registration.surname = "Doe";
        registration.username = "joh_do";
        registration.password = "Pass123!";
        
        boolean result = login.checkUserDetails(null, null);
        Assert.assertFalse(result, "Null credentials should return false");
    }
    
    @Test
    public void testLoginWithEmptyCredentials() {
        // Set up registration data
        registration.name = "John";
        registration.surname = "Doe";
        registration.username = "joh_do";
        registration.password = "Pass123!";
        
        boolean result = login.checkUserDetails("", "");
        Assert.assertFalse(result, "Empty credentials should return false");
    }
}

