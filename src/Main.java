import java.util.Scanner;
void main() {
    final Scanner INPUT = new Scanner(System.in);
    BankAccount account = null;
    while(true){
        if (account == null){
            System.out.println("[L]og-in, [S]ign-up, or [Q]uit?");
            System.out.print("> ");
            switch (INPUT.nextLine().toUpperCase()){
                case "L":
                    account = BankAccount.login(INPUT);
                    break;
                case "S":
                    account = BankAccount.signup(INPUT);
                    break;
                case "Q":
                    System.exit(0);
                    break;
        }

        }
        if (account != null){
            System.out.println("[D]eposit, [W]ithdraw, [V]iew Account, [L]og-out, or [Q]uit?");
            System.out.print("> ");
            switch (INPUT.nextLine().toUpperCase()){
                case "D":
                    System.out.println("Deposit Amount: ");
                    account.deposit(Double.parseDouble(INPUT.nextLine()));
                    break;
                case "W":
                    System.out.println("Withdraw Amount: ");
                    account.withdraw(Double.parseDouble(INPUT.nextLine()));
                    break;
                case "V":
                    account.display();
                    break;
                case "L":
                    account = null;
                    break;
                case "Q":
                    System.exit(0);
                    break;
            }
        }
    }
}

static class BankAccount{
    public static ArrayList<BankAccount> all_accounts = new ArrayList<>();
    final private String username;
    final private String password;
    private Double balance;

    public BankAccount(String username, String password){
        this.username = username;
        this.password = password;
        this.balance = 0.00;
    }

    public static BankAccount signup(Scanner INPUT){
        System.out.print("Username:");
        String username = INPUT.nextLine();
        System.out.print("Password:");
        String password = INPUT.nextLine();
        BankAccount account = new BankAccount(username, password);
        all_accounts.add(account);
        return account;
    }

    public void deposit(Double amount){
        this.balance += amount;
    }

    public void withdraw(Double amount){
        if (amount < this.balance) {
            this.balance -= amount;
        } else{
            System.out.println("Insufficient Balance");
        }
    }

    public void display(){
        System.out.println(this.username);
        System.out.println("----------------");
        System.out.print("Your Balance: ");
        System.out.println(this.balance);
    }

    public static BankAccount login(Scanner INPUT){
        System.out.print("Username:");
        String username = INPUT.nextLine();
        System.out.print("Password:");
        String password = INPUT.nextLine();
        for (BankAccount account : all_accounts){
            if (account.username.equals(username)){
                if (account.password.equals(password)){
                    System.out.println("Sign-in Successful!");
                    return account;
                }
            }
        }
        System.out.println("Sign-in failed. Incorrect Username or Password");
        return null;
    }
}