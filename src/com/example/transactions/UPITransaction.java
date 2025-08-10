package com.example.transactions;
import com.example.util.Logger;

public class UPITransaction  implements TransactionProcessor, Logger{

    @Override
    public void process(double amount) {
        if(TransactionProcessor.validate(amount))
        {
            logInfo("UpI payment of " + amount + " processed. ");
        }
        else{
            logInfo("Invalid UPI amount.");
        }
    }

    @Override
    public boolean refund(double amount) {
        if(TransactionProcessor.validate(amount))
        {
            logInfo("UPI refund of " + amount + " successful.");
            return true;
        }
        logInfo("UPI refund failed.");
        return false;
    }
}
