package com.activity;

/**
 * The class that determines if a given year is a leap year or 
 * not based on the following criteria: 
 * A year is a leap year if it is divisible by 4. 
 * However, a year is not a leap year if it is divisible by 100 
 * unless it is also divisible by 400.
 * 
 * NOTE: Do NOT edit anything in this program.
 */
public class LeapYear {

    private int year;

    public LeapYear(int year) {
        this.year = year;
    }

    public boolean isLeapYear() {
        if (year < 0) {
            throw new IllegalArgumentException("Year cannot be negative");
        }
        return (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0));
    }

    /**
     * Do not include the main() in your JUnit test cases. 
     * You may use the sample inputs for your JUnit test cases.
     */
    public static void main(String[] args) {
        // Test case 1: Divisible by 400, hence leap year
        LeapYear leapYear1 = new LeapYear(2000);
        // Output: true
        System.out.println(leapYear1.isLeapYear()); 

        // Test case 2: Divisible by 100, but not by 400, 
        // hence not a leap year
        LeapYear leapYear2 = new LeapYear(1900);
        // Output: false
        System.out.println(leapYear2.isLeapYear()); 

        // Test case 3: Divisible by 4, but not by 100, hence leap year
        LeapYear leapYear3 = new LeapYear(2016);
        // Output: true
        System.out.println(leapYear3.isLeapYear()); 

        // Test case 4: Not divisible by 4, hence not a leap year
        LeapYear leapYear4 = new LeapYear(2017);
        // Output: false
        System.out.println(leapYear4.isLeapYear()); 
    }
}