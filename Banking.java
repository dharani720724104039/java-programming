class Banking {

    double balance = 100000;

    // 1. NEFT Transfer
    void transferFund(long accountNo, double amount) {

        if (amount <= balance) {
            balance -= amount;

            System.out.println("NEFT Transfer Successful");
            System.out.println("Account No: " + accountNo);
            System.out.println("Amount: Rs." + amount);
            System.out.println("Transaction Fee: Rs.0");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    void transferFund(String upiId, double amount) {

        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected");
            System.out.println("Amount exceeds Rs.1 Lakh");
        } else if (amount <= balance) {
            balance -= amount;

            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: Rs." + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS Transfer
    void transferFund(long accountNo,
                      double amount,
                      boolean immediate) {

        if (immediate) {

            double fee = 5 + (5 * 18 / 100.0);
            double total = amount + fee;

            if (total <= balance) {
                balance -= total;

                System.out.println("IMPS Transfer Successful");
                System.out.println("Account No: " + accountNo);
                System.out.println("Amount: Rs." + amount);
                System.out.println("Transaction Fee: Rs." + fee);
                System.out.println("Total Debit: Rs." + total);
            } else {
                System.out.println("Insufficient Balance");
            }

        } else {
            // Delegate to NEFT method
            transferFund(accountNo, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void transferFund(String mobileNo, int amount) {

        if (amount <= balance) {
            balance -= amount;

            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Mobile No: " + mobileNo);
            System.out.println("Amount: Rs." + amount);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String[] args) {

        Banking bank = new Banking();

        bank.transferFund(123456789L, 5000.0);

        System.out.println();

        bank.transferFund("dharani@upi", 2000.0);

        System.out.println();

        bank.transferFund(987654321L, 10000.0, true);

        System.out.println();

        bank.transferFund("9876543210", 1000);

        System.out.println();

        System.out.println("Final Balance: Rs." + bank.balance);
    }
}