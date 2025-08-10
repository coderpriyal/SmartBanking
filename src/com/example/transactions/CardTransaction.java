package com.example.transactions;
import com.example.util.Logger;

public class CardTransaction implements TransactionProcessor, Logger
{
    @Override
    public void process(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("Card payment of " + amount + " processed.");
        } else {
            logInfo("Invalid card amount.");
        }
    }
    @Override
    public boolean refund(double amount) {
        if (TransactionProcessor.validate(amount)) {
            logInfo("Card refund of " + amount + " successful.");
            return true;
        }
        logInfo("Card refund failed.");
        return false;
    }


}
