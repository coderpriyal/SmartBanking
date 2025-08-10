package com.example.util;

public class Utils {
    public static final String BANK_NAME = "SmartBank";
    public static final String IFSC_CODE = "SMRT0001234";

    public static void printMessages(String... messages) {
        for (String msg : messages) {
            System.out.println(msg);
        }
    }
}
