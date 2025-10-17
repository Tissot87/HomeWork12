//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Product product1 = new Product(1, "sugar", 1, "2");

        Product product2 = new Product(2, "salt", 3, "2");

        Product product3 = new Product(3, "pepper", 5, "2");

        System.out.println(product1);

        System.out.println(product2);

        System.out.println(product3);

        System.out.println(product2.equals(product1));

        System.out.println(product2.equals(product3));

        System.out.println(product1.equals(product3));

        Order order1 = new Order("Ivan", new Product[]{product1, product2});
        Order order2 = new Order("Misha", new Product[]{product1, product2});
        Order order3 = new Order("Masha", new Product[]{product3, product1, product2});

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);

        System.out.println(order1.comporisonOfOrders(order2));
        System.out.println(order1.comporisonOfOrders(order3));
        System.out.println(order2.comporisonOfOrders(order3));

    }
}