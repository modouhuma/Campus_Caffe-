import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Order {
    private final List<OrderItem> items = new ArrayList<>();

    public void addItem(OrderItem item){
       items.add(item);
    }

    public List<OrderItem> getItems(){
        return List.copyOf(items);
    }
    public double getSubtotal(){
        double sum = 0.0;
        for(OrderItem item: items){
            sum += item.getPrice();
        }

        return sum;
    }

    public double getDiscountRate(DayOfWeek day){
        return switch(day){
            case MONDAY -> 0.10;
            case TUESDAY -> 0.10;
            default -> 0.00;
        };
    }
    public double getTotal(){
        double subtotal = getSubtotal();
        double discountRate = getDiscountRate(LocalDate.now().getDayOfWeek());
        return subtotal * (1.0 - discountRate);
    }


}
