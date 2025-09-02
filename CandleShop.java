import java.util.Scanner;

public class CandleShop {

    public static void main(String[] args) {

        System.out.println("*******************************");
        System.out.println("Project 3");
        System.out.println("*******************************");
        // Add code here
        Scanner input = new Scanner(System.in);
        System.out.println("Enter candle info on the following lines : ");

        // Prompt User to enter information //

        System.out.print("Enter name of Candle 1 : ");
        String name1 = input.nextLine();
        double price1 = 0.0;
        while (price1 <= 0){
            System.out.print("Enter price for Candle 1 : ");
            price1 = input.nextDouble();
            if (price1 <= 0){
                System.out.println("Price must be a postive value, dummy");
            }

        }
        int burn1 = 0;
        while (burn1 <= 0){
            System.out.print("Enter Burn Time for Candle 1 : ");
            burn1 = input.nextInt();
            if (burn1 <=0){
                System.out.println("Burn Time must be a positive number, silly goose");
            }
        }
        Candle candle1 = new Candle (name1, 1, price1, burn1);
        input.nextLine();

        System.out.print("Enter name of Candle 2 : ");
        String name2 = input.nextLine();
        double price2 = 0.0;
        while (price2 <= 0){
            System.out.print("Enter price for Candle 2 : ");
            price2 = input.nextDouble();
            if (price2 <= 0){
                System.out.println("Price must be a postive value, dummy");
            }
        }
        int burn2 = 0;
        while (burn2 <= 0){
            System.out.print("Enter Burn Time for Candle 2 : ");
            burn2 = input.nextInt();
            if (burn2 <=0){
                System.out.println("Burn Time must be a positive number, silly goose");
            }
        }
        Candle candle2 = new Candle (name2, 2, price2, burn2);
        input.nextLine();

        System.out.print("Enter name of Candle 3 : ");
        String name3 = input.nextLine();
        double price3 = 0.0;
        while (price3 <= 0){
            System.out.print("Enter price for Candle 3 : ");
            price3 = input.nextDouble();
            if (price3 <= 0){
                System.out.println("Price must be a postive value, dummy");
            }
        }
        int burn3 = 0;
        while (burn3 <= 0){
            System.out.print("Enter Burn Time for Candle 3 : ");
            burn3 = input.nextInt();
            if (burn3 <=0){
                System.out.println("Burn Time must be a positive number, silly goose");
            }
        }
        Candle candle3 = new Candle (name3, 3, price3, burn3);
        input.nextLine(); 

        // Prompt user about how many candles they want //
        System.out.println("Enter the amount of each type of candle that you want. ");
        System.out.print(name1 + ": ");
        int amount1 = input.nextInt();
        System.out.print(name2 + ": ");
        int amount2 = input.nextInt();
        System.out.print(name3 + ": ");
        int amount3 = input.nextInt();
        
        double total = (amount1 * candle1.getCost()) + (amount2 * candle2.getCost()) + (amount3 * candle3.getCost());
        double discount = 0.0;

        if (total > 100){
            discount = 0.2 * total;
        }else if (total > 55){
            discount = 0.1 * total;
        }else if (total > 35){
            discount = 0.07 * total;
        }else if (total > 20){
            discount = 0.05 * total;
        }else {
            discount = 0 * total;
        }

        double discountTotal = total - discount;
        

        // total burn time calculations //
        int totalBurnTime = (amount1 * candle1.getTime()) + (amount2 * candle2.getTime()) + (amount3 * candle3.getTime());
        double costPerMinute = discountTotal / totalBurnTime;

        
        int i = 0;
        System.out.println("Summary of your order");
        System.out.println(amount1 + " type " + candle1.getType() + "( " + name1 + ") candles: ");
        for (i = 1; i <= amount1; i++){
            System.out.print(" * ");
        }
        System.out.println();
        System.out.println(amount2 + " type " + candle2.getType() + "( " + name2 + ") candles: ");
        for (i =1; i <= amount2; i++){
            System.out.print(" & ");
        }
        System.out.println();
        System.out.println(amount3 + " type " + candle3.getType() + "( " + name3 + ") candles: ");
        for (i =1; i <= amount3; i++){
            System.out.print(" # ");
        }
        System.out.println(" ");
        System.out.println("Discounted total $" + discountTotal);
        System.out.println("Your burn time" + totalBurnTime + "minutes and cost you" + String.format("%.2f", costPerMinute) + " cents per minute" );


    







        
    }//end main
}// end class
