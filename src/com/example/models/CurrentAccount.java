package com.example.models;

public class CurrentAccount extends Account{
    public CurrentAccount(String accNo, String custName, double bal)
    {
        super(accNo, custName, bal);
    }

    @Override
    public double calculateMonthlyInterest()
    {
        return balance * 0.03 / 12;
    }
}
