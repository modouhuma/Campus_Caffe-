import jdk.swing.interop.SwingInterOpUtils;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Locale;
import java.util.Scanner;

public class MainTwo {
    public static void main(String[] args){

//        Drink drink1 = Drink.ATTAYA;
//        Drink drink2 = Drink.COFFEE;
//        Drink drink3 = Drink.JUICE;
//        Drink drink4 = Drink.TEA;


        Scanner scanner = new Scanner(System.in);
        Order order = new Order();


        System.out.println("--MENU--");
        for(Drink drink: Drink.values()){
            System.out.println(drink + " " + drink.getDisplayName() + " "+  drink.getBasePrice() + " GMD");
        }

       while(true){
           System.out.print("Enter a drink of your choice: ");
           String choice = scanner.nextLine().trim().toUpperCase();
//           if(choice.equalsIgnoreCase("done")){
//               break;
//           }


           System.out.print("Enter the size of the drink(small = 1x, medium = 1.5x, large = 2.0x): ");
           String Dsize = scanner.nextLine().trim().toUpperCase();

           System.out.print("Enter the quantity you want: ");
           String qty = scanner.nextLine().trim();

           try{
               Drink drinkChoice = Drink.valueOf(choice.toUpperCase(Locale.ROOT));
               Size size = Size.valueOf(Dsize);
               int quantity = Integer.parseInt(qty);

               order.addItem(new OrderItem(drinkChoice, size, quantity));
               System.out.println("Added");
                break;
           }
           catch(IllegalArgumentException e){
               System.out.println("Invalid input " + e.getMessage() + " Please try again");

           }
       }

        DayOfWeek today = LocalDate.now().getDayOfWeek();
        double subtotal = order.getSubtotal();
        double discountRate = order.getDiscountRate(today);
        double discountAmount = subtotal * discountRate;
        double total = order.getTotal();

        System.out.println("-- Receipt for  "+ today + " --");

        for(OrderItem item: order.getItems()){
            System.out.println("Drink: " + item.getDrink().getDisplayName() +
                    "\n Size: " + item.getSize() + "\nQuantity: " + item.getQuantity());
        }

        System.out.printf("Subtotal: %.2f GMD%n", subtotal);
        System.out.printf("Discount (%s): -%.2f GMD%n", today, discountAmount);
        System.out.printf("Total:    %.2f GMD%n", total);

        scanner.close();

    }
}
