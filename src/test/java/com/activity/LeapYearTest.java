package com.activity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class LeapYearTest {
    private LeapYear leapYear;

    @Test
    @DisplayName(
        "Throws Illegal Argument Exception when year is less than zero."
    )
    void testIsLeapYear_negativeYear_throwsIllegalArgumentException() {
        //Assign
        int testYear = -2000;
        leapYear = new LeapYear(testYear);
        
        //Act & Assert
        assertThrows(
            IllegalArgumentException.class,
            () -> leapYear.isLeapYear()
        );
    }

    @Test
    @DisplayName("Returns True when year is divisible by 400.")
    void testIsLeapYear_divisibleBy400_returnsTrue() {
        //Assign
        int testYear = 2000;
        leapYear = new LeapYear(testYear);
        
        //Act
        boolean result = leapYear.isLeapYear();

        //Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Returns False when year is divisible by 100 but not by 400.")
    void testIsLeapYear_divisibleBy100NotBy400_returnsFalse() {
        //Assign
        int testYear = 1900;
        leapYear = new LeapYear(testYear);
        
        //Act
        boolean result = leapYear.isLeapYear();

        //Assert
        assertFalse(result);
    }

    @Test
    @DisplayName("Returns True when year is divisible by 4 but not by 100.")
    void testIsLeapYear_divisibleBy4NotBy100_returnsTrue() {
        //Assign
        int testYear = 2016;
        leapYear = new LeapYear(testYear);
        
        //Act
        boolean result = leapYear.isLeapYear();

        //Assert
        assertTrue(result);
    }

    @Test
    @DisplayName("Returns False when year is not divisible by 4.")
    void testIsLeapYear_notDivisibleBy4_returnsFalse() {
        //Assign
        int testYear = 2017;
        leapYear = new LeapYear(testYear);
        
        //Act
        boolean result = leapYear.isLeapYear();

        //Assert
        assertFalse(result);
    }
}
