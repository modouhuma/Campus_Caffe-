public class OrderItem {
    private final Drink drink;
    private final Size size;
    private final int quantity ;

    OrderItem(Drink drink, Size size, int quantity){
        this.drink = drink;
        this.size = size;
        this.quantity = quantity;
    }

    public double getQuantity(){
        if(quantity <= 0){
            System.out.println("Quantity must be greater than 0");
        }
        return this.quantity;
    }

    public Drink getDrink(){
        return drink;
    }

    public Size getSize(){
        return size;
    }

    public double getPrice(){
        return drink.getBasePrice() * size.getMultiplier() * quantity;
    }
}
