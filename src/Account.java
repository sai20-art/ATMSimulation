public class Account {
    private String accountNumber;
    private int pin;
    private float balance;

    public Account(String accountNumber, int pin, float balance){
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }
    public String getAccountNumber(){
        return accountNumber;
    }
    public boolean validatePin(int enteredPin){
        return this.pin == enteredPin;
    }
    public boolean checkPin(int enteredPin){
        return this.pin == enteredPin;
    }
    public double getBalance() {
        return balance;
    }
    public void deposit(double amount){
        if (amount > 0) {
            balance += amount;
            System.out.println("Amount deposited successfully");
        }
        else {
            System.out.println("Invalid Deposit Amount");
        }
    }
    public boolean withdraw(double amount){
        if(amount <= 0){
            balance -= amount;
            System.out.println("Invalid Withdrawal Amount");
            return false;
        }
        if (amount > balance){
            System.out.println("Insufficient Balance");
            return false;
        }
        balance -= amount;
        System.out.println("Please collect your cash");
        return true;
    }
}
