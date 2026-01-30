package com.bank.bankapps;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.*;

@RestController
public class BankController {

    // Using Arrays.asList to fix the constructor error
    private static UserAccount myAccount = new UserAccount("Sanjay", 50000.0, Arrays.asList(100, -50));
    private static UserAccount spareAccount = new UserAccount("Aswin", 50000.0, Arrays.asList(100, -50));
    private static UserAccount multipleAccount = new UserAccount("dummy-account", 50000.0, Arrays.asList(100, -50));

    @GetMapping("/all-accounts")
    public UserAccount[] getAll() {
        return new UserAccount[] { myAccount, spareAccount, multipleAccount };
    }

    @GetMapping("/deposit")
    public String deposit(@RequestParam String name, @RequestParam double amount) {
        UserAccount target;
        
        if (name.equalsIgnoreCase("Sanjay")) {
            target = myAccount;
        } else if (name.equalsIgnoreCase("Aswin")) {
            target = spareAccount;
        } else if (name.equalsIgnoreCase("dummy-account")) {
            target = multipleAccount;
        } else {
            return "Account not found!";
        }

        // 1. Update the Balance
        target.setBalance(target.getBalance() + amount);
        
        // 2. Update the Transaction History!
        target.addTransaction((int)amount); 
        
        return "Deposit to " + name + " successful! New balance: " + target.getBalance();
    }
}



































