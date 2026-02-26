import java.util.ArrayList;
import java.util.Scanner;

public class ATM {
    private ArrayList<Account> accounts = new ArrayList<>();
    private Scanner sc= new Scanner(System.in);

    public ATM(){
        accounts.add(new Account("1001",1234,20000));
        accounts.add(new Account("1002",2004,80000));
        accounts.add(new Account("9848",2878,50000));
    }
    private Account findAccount(String accNumber){
        for (Account acc : accounts) {
            if (acc.getAccountNumber().equals(accNumber)){
                return acc;
            }
        }
        return null;
    }
    public void start(){
        System.out.println("==== Welcome To ATM ====");
        System.out.println("Enter Account Number");
        String accNumber = sc.nextLine();

        Account account = findAccount(accNumber);
        if (account == null){
            System.out.println("Account not found");
            return;
        }
        System.out.println("Enter PIN");
        int pin = sc.nextInt();

        if (!account.validatePin(pin)){
            System.out.println("Invalid pin");
            return;
        }
        System.out.println("Login Successful");
        showMenu(account);
    }
    private void showMenu(Account account){
        int choice;
        do {
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("Choose Option");

            choice = sc.nextInt();
            switch (choice){
                case 1:
                    System.out.println("Balance :"+ account.getBalance());
                    break;
                case 2:
                    System.out.println("Enter Deposit Amount :");
                    double depositAmount = sc.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 3:
                    System.out.println("Enter Withdrawal Amount :");
                    double withdrawAmount = sc.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 4:
                    System.out.println("Thank You For Using ATM");
                    break;
                default:
                    System.out.println("Invalid Choice");
            }
        }
        while (choice != 4);
    }
}
