package com.example.util;

public interface Logger
{
    default void logInfo(String message)
    {
        System.out.println(" INFO: " + format(message));
    }
    static String format(String message) {
        return "[SmartBank LOG] " + message;
    }
}
