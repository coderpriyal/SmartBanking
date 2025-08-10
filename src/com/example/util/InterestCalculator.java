package com.example.util;
@FunctionalInterface
public interface InterestCalculator
{
    double calculate(double principal, double rate, int years);

}
