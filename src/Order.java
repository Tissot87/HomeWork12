import java.util.Arrays;

public class Order {

    String customer;

    Product[] basket;

    public Order(String customer, Product[] basket) {
        this.customer = customer;
        this.basket = basket;
    }

    @Override
    public String toString(){
        return "Покупатель " + customer + ", его покупки " + Arrays.toString(basket);
    }

    public boolean comporisonOfOrders(Order order){
        if (this.equals(order)) {return true;}
        if (customer.equals(order.customer) && Arrays.equals(basket, order.basket)) {return true;}
        return false;
    }
}
