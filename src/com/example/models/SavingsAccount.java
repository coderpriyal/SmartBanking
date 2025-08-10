package com.example.models;

public class SavingsAccount extends Account{
    public SavingsAccount(String accNo, String custName, double bal)
    {
        super(accNo, custName, bal);
    }

    @Override
    public double calculateMonthlyInterest()
    {
        return balance * 0.04 / 12;
    }

    public void applyCashback(String type) {
        System.out.println("Cashback applied: " + type + " (default 2%)");

    }

    public void applyCashback(String type, double percent)
    {
        double cashback = balance * (percent / 100);
        balance += cashback;
        System.out.println("Cashback of: " + cashback + " applied for " + type);
    }
}
