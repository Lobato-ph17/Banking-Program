import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args){
        
        // Declare Variables

        
        double balance = 0;
        boolean isRuning = true;
        int choice;

        
        while(isRuning){
             // Display Menu

            System.out.println("****-----****");
            System.out.println("Banking Program");
            System.out.println("****-----****");
            System.out.println("1. Show Balance");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Exit");
            System.out.println("****-----****");

            // Get and process user choices

            System.out.print("Enter your choice (1-4): ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1 -> showBalance(balance);
                case 2 -> balance += deposit();
                case 3 -> balance -= withdraw(balance);
                case 4 -> isRuning = false;
                default -> System.out.println("invalid Choice");
                    
                
            
            }
        }

        System.out.println("-----------******------------");
        System.out.println("Thank you! have a nice day ^^");

        scanner.close();
    }

    static void showBalance(double balance){
        System.out.printf("$%.2f\n", balance);
    }
   
    static double deposit(){    

        double amount;

        System.out.printf("Type the amount u want to deposit: $");
        amount = scanner.nextDouble();

        if(amount <0){
            System.out.println("Amount can't be negative");
            return 0;
        } else{
            return amount;
        }

    }

    static double withdraw(double balance){

        double amount;

        System.out.print("Enter the amount to be withdraw: $");
        amount = scanner.nextDouble();

        if(amount > balance) {
            System.out.println("Insuficient funds");
            return 0;
        }else if(amount < 0){
            System.out.println("Amount can't be negative T.T");
            return 0;
        }else {
            return amount;
        }
        
    }


}