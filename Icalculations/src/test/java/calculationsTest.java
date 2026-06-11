/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit4TestClass.java to edit this template
 */

import com.mycompany.icalculations.Calculations;
import com.mycompany.icalculations.FurnitureStorageForm;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;

/**
 *
 * @author Siyanda
 */
public class calculationsTest {
    
    public calculationsTest() {
    }
    
    @BeforeClass
    public static void setUpClass() {
    }
    
    @AfterClass
    public static void tearDownClass() {
    }
    
    @Before
    public void setUp() {
    }
    
    @After
    public void tearDown() {
    }

    /**
     * Test of main method, of class FurnitureStorageForm.
     */
   
@Test
    public void GetVat_WithValidData_ReturnsCorrectValue() {
        // Arrange
        double price = 1000.0;
        int duration = 3;
        Calculations calc = new Calculations(price, duration);
        
        // Act
        double expectedVat = 150.0;
        double actualVat = calc.GetVat();
        
        // Assert
        assertEquals(expectedVat, actualVat, 0.001, "VAT calculation error detected.");
    }

    @Test
    public void GetTotal_WithValidData_ReturnsCorrectValue() {
        // Arrange
        double price = 1000.0;
        int duration = 3;
        Calculations calc = new Calculations(price, duration);
        
        // Act
        double expectedTotal = 3450.0; // (1000 + 150) * 3
        double actualTotal = calc.GetTotal();
        
        // Assert
        assertEquals(expectedTotal, actualTotal, 0.001, "Total price calculation accumulation framework failure.");
    }

    private void assertEquals(double expectedVat, double actualVat, double d, String vat_calculation_error_detected) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
    
    
}
