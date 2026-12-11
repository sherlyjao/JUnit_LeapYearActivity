package com.activity;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.stream.Stream;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

public class LeapYearTest {
    private LeapYear leapYear;

    private boolean initializerTest(int year) {
        leapYear = new LeapYear(year);
        return leapYear.isLeapYear();
    }

    @DisplayName(
        "Throws Illegal Argument Exception when year is less than zero."
    )
    @ParameterizedTest
    @MethodSource
    void testIsLeapYear_negativeYear_throwsIllegalArgumentException(int year) {
        assertThrows(
            IllegalArgumentException.class,
            () -> initializerTest(year)
        );
    }

    static Stream<Arguments> testIsLeapYear_negativeYear_throwsIllegalArgumentException() {
        return Stream.of(
            Arguments.of(-2000),
            Arguments.of(-9),
            Arguments.of(-1)
        );
    }

    @ParameterizedTest
    @MethodSource
    @DisplayName("Returns True when year is divisible by 400.")
    void testIsLeapYear_divisibleBy400_returnsTrue(int year) {
        assertTrue(initializerTest(year));
    }

    static Stream<Arguments> testIsLeapYear_divisibleBy400_returnsTrue() {
        return Stream.of(
            Arguments.of(2000),
            Arguments.of('\u07d0'), //Should be error - char value to int 2000
            Arguments.of('ߐ') //Should be error
        );
    }

    @ParameterizedTest
    @MethodSource
    @DisplayName("Returns False when year is divisible by 100 but not by 400.")
    void testIsLeapYear_divisibleBy100NotBy400_returnsFalse(int year) {
        assertFalse(initializerTest(year));
    }

    static Stream<Arguments> testIsLeapYear_divisibleBy100NotBy400_returnsFalse() {
        return Stream.of(
            Arguments.of(1900),
            Arguments.of(1800),
            Arguments.of(1700) 
        );
    }

    @ParameterizedTest
    @MethodSource
    @DisplayName("Returns True when year is divisible by 4 but not by 100.")
    void testIsLeapYear_divisibleBy4NotBy100_returnsTrue(int year) {
        assertTrue(initializerTest(year));
    }

    static Stream<Arguments> testIsLeapYear_divisibleBy4NotBy100_returnsTrue() {
        return Stream.of(
            Arguments.of(2016),
            Arguments.of(2012),
            Arguments.of(2008) 
        );
    }

    @ParameterizedTest
    @MethodSource
    @DisplayName("Returns False when year is not divisible by 4.")
    void testIsLeapYear_notDivisibleBy4_returnsFalse(int year) {
        assertFalse(initializerTest(year));
    }

    static Stream<Arguments> testIsLeapYear_notDivisibleBy4_returnsFalse() {
        return Stream.of(
            Arguments.of(2017),
            Arguments.of(2021),
            Arguments.of(2025) 
        );
    }
}