import java.util.Scanner;

class BankAccount
{
    private String name;
    private String email;
    private String password;
    private double balance;

    BankAccount(String name, String email, String password)
    {
        this.name = name;
        this.email = email;
        this.password = password;
        this.balance = 0;
    }

    public String getEmail()
    {
        return email;
    }

    public boolean checkPassword(String pass)
    {
        return password.equals(pass);
    }

    public void deposit(double amount)
    {
        if(amount > 0)
        {
            balance += amount;
            System.out.println("₹" + amount + " deposited successfully.");
        }
        else
        {
            System.out.println("Invalid amount.");
        }
    }

    public void withdraw(double amount)
    {
        if(amount <= 0)
        {
            System.out.println("Invalid amount.");
        }
        else if(amount > balance)
        {
            System.out.println("Insufficient balance.");
        }
        else
        {
            balance -= amount;
            System.out.println("₹" + amount + " withdrawn successfully.");
        }
    }

    public void showBalance()
    {
        System.out.println("Current Balance: ₹" + balance);
    }

    public void showUser()
    {
        System.out.println("Account Holder: " + name);
        System.out.println("Email: " + email);
    }
}

public class BankApp
{
    static Scanner scanner = new Scanner(System.in);
    static BankAccount account = null;

    public static void main(String[] args)
    {
        while(true)
        {
            System.out.println("\n===== BANK APP =====");
            System.out.println("1. Create Account");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch(choice)
            {
                case 1:
                    createAccount();
                    break;

                case 2:
                    login();
                    break;

                case 3:
                    System.out.println("Thank you for using Bank App.");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    static void createAccount()
    {
        if(account != null)
        {
            System.out.println("Account already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Create Password: ");
        String password = scanner.nextLine();

        account = new BankAccount(name, email, password);

        System.out.println("Account created successfully.");
    }

    static void login()
    {
        if(account == null)
        {
            System.out.println("Create account first.");
            return;
        }

        System.out.print("Enter Email: ");
        String email = scanner.nextLine();

        System.out.print("Enter Password: ");
        String password = scanner.nextLine();

        if(account.getEmail().equals(email)
                && account.checkPassword(password))
        {
            System.out.println("Login successful.");
            bankingMenu();
        }
        else
        {
            System.out.println("Wrong credentials.");
        }
    }

    static void bankingMenu()
    {
        while(true)
        {
            System.out.println("\n===== USER MENU =====");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Profile");
            System.out.println("5. Logout");

            System.out.print("Choose: ");

            int choice = scanner.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter amount: ");
                    account.deposit(scanner.nextDouble());
                    break;

                case 2:
                    System.out.print("Enter amount: ");
                    account.withdraw(scanner.nextDouble());
                    break;

                case 3:
                    account.showBalance();
                    break;

                case 4:
                    account.showUser();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}