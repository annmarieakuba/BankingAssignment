//Akuba's Bank Account lab assignment
//10th October 2025.
//Assignment on classes ,objects and methods  in Java

public class BankAccount {
    // defining the attributes
    private AccountType acctType; // either current or savings 
    private String acctID; // the account ID 
    private double balance;
    private int numWithdrawals; // number of withdrawals
    private boolean inTheRed; // true if below min balance
    private double minBalance;
    private double interestRate;
    private double maintenanceFee;
    private int withdrawalLimit; // max withdrawals per month

    // constants for the minimum balances 
    public static final double CURRENT_ACCT_MIN_BALANCE = 1500.0;  // Current accounts must have at least 1500.0
    public static final double SAVINGS_ACCT_MIN_BALANCE = 600.0;   // Savings must have at least 600.00

    // constants for interest rates, maintenance fees and withdrawal limits 
    public static final double SAVINGS_ACCT_INTEREST_RATE = 0.05; // 5% annual interest rate for savings
    public static final double CURRENT_ACCT_MAINTENANCE_FEE = 12.0; // $12 monthly fee for current accounts
    public static final int SAVINGS_WITHDRAWAL_LIMIT = 2;  

    // constructor which initializes the bank account
    public BankAccount(AccountType type, String id) {
        this.acctType = type;
        this.acctID = id;
        this.balance = 0.0;
        this.numWithdrawals = 0;

        // checking if the account type is current or savings 
        if (type == AccountType.CURRENT) {
            this.minBalance = CURRENT_ACCT_MIN_BALANCE;
            this.interestRate = 0.0;
            this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
            this.withdrawalLimit = -1; // unlimited withdrawals 
        } else {
            this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
            this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
            this.maintenanceFee = 0.0;
            this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
        }

        // Check if the account is "in the red" (below minimum balance)
        this.inTheRed = this.balance < this.minBalance;
    }

    // Second constructor 
    public BankAccount(AccountType type, String id, double openingBalance) {
        this.acctType = type;
        this.acctID = id;
        this.balance = openingBalance;
        this.numWithdrawals = 0;

        if (type == AccountType.CURRENT) {
            this.minBalance = CURRENT_ACCT_MIN_BALANCE;
            this.interestRate = 0.0;
            this.maintenanceFee = CURRENT_ACCT_MAINTENANCE_FEE;
            this.withdrawalLimit = -1; // unlimited withdrawals 
        } else {
            this.minBalance = SAVINGS_ACCT_MIN_BALANCE;
            this.interestRate = SAVINGS_ACCT_INTEREST_RATE;
            this.maintenanceFee = 0.0;
            this.withdrawalLimit = SAVINGS_WITHDRAWAL_LIMIT;
        }

        // Check if the account is "in the red" (below minimum balance)
        this.inTheRed = this.balance < this.minBalance;
    }

    // Defining the getter methods
    public double getBalance() {
        return balance;
    }

    public AccountType getAccountType() {
        return acctType; // Give back the account type
    }

    public String getAcctID() {
        return acctID; // Give back the account ID
    }

    public double getMinBalance() {
        return minBalance; // Give back the minimum balance
    }

    // Withdraw method
    public boolean withdraw(double amount) {
        // CHECK 1: Withdrawal limit (only for savings)
        if (withdrawalLimit != -1 && numWithdrawals >= withdrawalLimit) {
            System.out.println("Sorry, could not perform withdrawal: Withdrawal limit exceeded.");
            return false; 
        }

        // CHECK 2: Is the account already below minimum?
        if (inTheRed) {
            System.out.println("Sorry, could not perform withdrawal: Account is in the red.");
            return false; 
        }

        // CHECK 3: Would this withdrawal make it go below minimum?
        if (balance - amount < minBalance) {
            System.out.println("Sorry, could not perform withdrawal: Insufficient balance.");
            return false; 
        }

        // If all checks pass, perform withdrawal
        balance -= amount;           
        numWithdrawals++;            
        inTheRed = balance < minBalance; // Update red status

        return true; // Successful withdrawal
    }

    // Deposit method 
    public void deposit(double amount) {
        balance += amount; // Add the money to the account balance
        inTheRed = balance < minBalance; // Check if still below minimum after deposit
    }

    // performMonthlyMaintenance method 
    public void performMonthlyMaintenance() {
        double earnedInterest = balance * (interestRate / 12.0); // Monthly interest
        balance += earnedInterest;
        balance -= maintenanceFee; // Deduct maintenance fee
        inTheRed = balance < minBalance;
        numWithdrawals = 0; // Reset withdrawal count for the new month

        // Print statements 
        System.out.printf("Earned Interest: $%.2f%n", earnedInterest);
        System.out.printf("Maintenance Fee: $%.2f%n", maintenanceFee);
        System.out.printf("New Balance: $%.2f%n", balance);

        if (inTheRed) {
            System.out.println("Warning: This account is in the red!");
        }
    }

    // Transfer method 
    public boolean transfer(boolean transferTo, BankAccount otherAccount, double amount) {
        if (transferTo) {
            // Transferring to  the other account 
            if (this.withdraw(amount)) {        // taking  money from this account
                otherAccount.deposit(amount);   // If successful, give it to the other account
                return true;                    // transfer worked
            } else {
                return false;                   // couldn't take money from this account
            }
        } else {
            // Transferring from the other account 
            if (otherAccount.withdraw(amount)) { // Try to take money from the other account
                this.deposit(amount);            // If successful, give it to this account
                return true;                     // transfer worked
            } else {
                return false;                    // couldn't take money from other account.
            }
        }
    }
}









  





































    
    
  


        





    
      
         
































    

