package com.yurii.pavlenko.app;

import java.util.function.Function;

/**
 * Simulates smart device firmware diagnostics using method references.
 * Follows Clean Code conventions and task templates.
 */
public class FirmwareLauncherApp {

    public static void main(String[] args) {
        // Create a converter using a static method reference.
        // Integer::toHexString is a reference to a static method that
        // matches the Function<Integer, String> signature.
        // (It takes an Integer and returns a String).
        Function<Integer, String> hexConverter = Integer::toHexString;

        // Apply the converter to the test value 255.
        String hexCode = hexConverter.apply(255);

        // Output the result to the console.
        System.out.println(hexCode);
    }
}