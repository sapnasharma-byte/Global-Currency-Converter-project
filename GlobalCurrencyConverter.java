import java.util.*;
public class GlobalCurrencyConverter {
         // Exchange Rates                
    static final double USD_TO_INR = 83.0;    
    static final double USD_TO_EUR = 0.92;     
    static final double EUR_TO_INR = 90.0;     

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {                        
            System.out.println("\n===== GLOBAL CURRENCY CONVERTER ====="); 

            System.out.println("1. USD to INR");             
            System.out.println("2. INR to USD");             
            System.out.println("3. USD to EUR");           
            System.out.println("4. EUR to INR");        
            System.out.println("5. Exit");                

            System.out.print("Enter Choice: ");           
            int choice = sc.nextInt();

            if (choice == 5) {                               
                System.out.println("Thank You!");
                break;
            }
            System.out.print("Enter Amount: ");         
            double amount = sc.nextDouble();

            double result;             
                                        
            switch (choice) {             

                case 1:
                    result = amount * USD_TO_INR;                              
                    System.out.println("Converted Amount = ₹" + result);
                    break;

                case 2:
                    result = amount / USD_TO_INR;
                    System.out.println("Converted Amount = $" + result);
                    break;

                case 3:
                    result = amount * USD_TO_EUR;
                    System.out.println("Converted Amount = €" + result);
                    break;

                case 4:
                    result = amount * EUR_TO_INR;
                    System.out.println("Converted Amount = ₹" + result);
                    break;

                default:                                                     
                    System.out.println("Invalid Choice!");        
            }
        }

        sc.close();
    }
}
