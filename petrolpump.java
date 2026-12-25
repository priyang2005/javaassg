import java.util.*;
public class petrolpump{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the price of speed petrol per litre: ");
        double Price=sc.nextDouble();
        System.out.println("The price of speed petrol per litre is: " + Price);
        System.out.println("\n----PETROL PUMP MENU----");
        System.out.println("1. Fixed volume of petrol(1 to 50 litres)");
        System.out.println("2. Fixed amount of money(10 to 500)");
        System.out.print("Enter your choice: ");
        int choice=sc.nextInt();
        switch(choice){
            case 1:
                System.out.println("\nLitres\t\tAmount to be paid");
                for(int litres=1;litres<=50;litres++){
                    double amount=litres*Price;
                    System.out.println(litres + "\t\t" + amount);
                }
                break;
            case 2:
                System.out.println("\nAmount\t\tLitres of petrol");
                for(int amount=10;amount<=500;amount+=10){
                    double litres=amount/Price;
                    System.out.println(amount + "\t\t" + litres);
                }
                break;
            default:
                System.out.println("Invalid choice! Please select either 1 or 2.");
                break;
        }
        sc.close();
    }
}
