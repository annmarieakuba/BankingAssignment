

public class TestBankAccount {

    public static void main(String[] args) {

        // Test 1: Create different types of accounts
        System.out.println("1. Creating accounts");

        BankAccount acc1 = new BankAccount(AccountType.CURRENT, "CUR101");
        BankAccount acc2 = new BankAccount(AccountType.SAVINGS, "SAV101");
        BankAccount acc3 = new BankAccount(AccountType.CURRENT, "CUR102", 2500.0);
        BankAccount acc4 = new BankAccount(AccountType.SAVINGS, "SAV102", 1200.0);

        System.out.println("Created: " + acc1.getAcctID() + " | Type: " + acc1.getAccountType() + " | Balance: $" + acc1.getBalance());
        System.out.println("Created: " + acc2.getAcctID() + " | Type: " + acc2.getAccountType() + " | Balance: $" + acc2.getBalance());
        System.out.println("Created: " + acc3.getAcctID() + " | Opening Balance: $" + acc3.getBalance());
        System.out.println("Created: " + acc4.getAcctID() + " | Opening Balance: $" + acc4.getBalance());
        System.out.println();

        // Test 2: Deposit money
        System.out.println("2. Testing deposits");
        acc1.deposit(800.0);
        acc2.deposit(600.0);
        System.out.println("Deposited $600 to CUR101 ; New balance: $" + acc1.getBalance());
        System.out.println("Deposited $400 to SAV101 ; New balance: $" + acc2.getBalance());
        System.out.println();

        // Test 3: Withdraw money
        System.out.println("3. Testing withdrawals");
        boolean ok1 = acc3.withdraw(200.0);
        System.out.println("Withdrawing $300 from CUR102 ; " + (ok1 ? "Successful" : "Failed") + " | Balance: $" + acc3.getBalance());
        boolean ok2 = acc4.withdraw(250.0);
        System.out.println("Withdrawing $150 from SAV102 ; " + (ok2 ? "Successful" : "Failed") + " | Balance: $" + acc4.getBalance());
        System.out.println();

        // Test 4: Check withdrawal failure
        System.out.println("4. Withdrawal failures");
        boolean fail1 = acc1.withdraw(2000.0);
        System.out.println("Tried to withdraw $2000 from CUR101 ; " + (fail1 ? "Success" : "Failed (Insufficient funds)"));

        acc4.withdraw(100.0); // 2nd withdrawal
        boolean fail2 = acc4.withdraw(50.0); // 3rd withdrawal → should fail
        System.out.println("Third withdrawal from SAV102  " + (fail2 ? "Success" : "Failed (Limit reached)"));
        System.out.println();

        // Test 5: Monthly maintenance
        System.out.println("5. Monthly maintenance");
        System.out.println("Before: CUR102 = $" + acc3.getBalance());
        acc3.performMonthlyMaintenance();
        System.out.println("After maintenance: CUR102 = $" + acc3.getBalance());

        System.out.println("Before: SAV102 = $" + acc4.getBalance());
        acc4.performMonthlyMaintenance();
        System.out.println("After maintenance: SAV102 = $" + acc4.getBalance());
        System.out.println();

        // Test 6: Transfer funds
        System.out.println("6. Testing transfers");
        BankAccount sender = new BankAccount(AccountType.CURRENT, "CUR200", 3000.0);
        BankAccount receiver = new BankAccount(AccountType.SAVINGS, "SAV200", 800.0);

        System.out.println("Before transfer:");
        System.out.println("Sender (CUR200): $" + sender.getBalance());
        System.out.println("Receiver (SAV200): $" + receiver.getBalance());

        boolean t1 = sender.transfer(true, receiver, 700.0);
        System.out.println("Transfer $700 from CUR200 to SAV200: " + (t1 ? "Success" : "Failed"));
        System.out.println("Sender balance: $" + sender.getBalance());
        System.out.println("Receiver balance: $" + receiver.getBalance());

        boolean t2 = receiver.transfer(false, sender, 300.0);
        System.out.println("Transfer $300 from SAV200 to CUR200: " + (t2 ? "Success" : "Failed"));
        System.out.println("Sender balance: $" + sender.getBalance());
        System.out.println("Receiver balance: $" + receiver.getBalance());
        System.out.println();

        // Test 7: Red zone test
        System.out.println("7. Testing account below minimum");
        BankAccount lowBalAcc = new BankAccount(AccountType.CURRENT, "LOW001", 100.0);
        System.out.println("Created account LOW001 with balance $" + lowBalAcc.getBalance());
        boolean tryWithdraw = lowBalAcc.withdraw(50.0);
        System.out.println("Trying to withdraw $50  " + (tryWithdraw ? "Success" : "Failed - In the red"));
        System.out.println();

        // Test 8: Boundary test 
        System.out.println("8. Boundary case test");
    
        BankAccount minAcc = new BankAccount(AccountType.SAVINGS, "MIN001", 600.0);
        System.out.println("SAVINGS account with balance $600 (exactly at min)");
        boolean testMin = minAcc.withdraw(100.0);
        System.out.println("Withdraw $100  " + (testMin ? "Success" : "Failed") + " | New balance: $" + minAcc.getBalance());
        System.out.println();

    }
}
