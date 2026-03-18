public class Main {
    public static void main(String[] args) {

        Product pr1 = new Product(1, "apple", 100, "fruit");
        Product pr2 = new Product(1, "яблоко", 120, "fruit");
        Product pr3 = new Product(2, "banana", 90, "fruit");
        Product pr4 = new Product(1, null, 100, null);

        System.out.println(pr1);
        System.out.println(pr2);
        System.out.println(pr3);
        System.out.println(pr4);
        System.out.println();

        System.out.println("pr1.equals(pr2): " + pr1.equals(pr2));
        System.out.println("pr1.equals(pr3): " + pr1.equals(pr3));
        System.out.println("pr1.equals(pr4): " + pr1.equals(pr4));
        System.out.println("pr2.equals(pr3): " + pr2.equals(pr3));
        System.out.println("pr2.equals(pr4): " + pr2.equals(pr4));
        System.out.println("pr3.equals(pr4): " + pr3.equals(pr4));
        System.out.println();

        Product[] basket1 = new Product []{pr1, pr3};
        Product[] basket2 = new Product []{pr1, pr3};
        Product[] basket3 = new Product[]{pr3, pr4};
        Product[] basket4 = new Product[]{pr1, pr2};

        Order order1 = new Order("Иван", basket1);
        Order order2 = new Order("Пётр", basket2);
        Order order3 = new Order("Иван", basket2);
        Order order4 = new Order("Иван", basket3);
        Order order5 = new Order("Пётр", basket4);

        System.out.println(order1);
        System.out.println(order2);
        System.out.println(order3);
        System.out.println(order4);
        System.out.println(order5);
        System.out.println();

        System.out.println("order1.equals(order2): " + order1.equals(order2));
        System.out.println("order1.equals(order3): " + order1.equals(order3));
        System.out.println("order1.equals(order4): " + order1.equals(order4));
        System.out.println("order1.equals(order5): " + order1.equals(order5));
        System.out.println("order2.equals(order3): " + order2.equals(order3));
        System.out.println("order2.equals(order4): " + order2.equals(order4));
        System.out.println("order2.equals(order5): " + order2.equals(order5));
        System.out.println("order3.equals(order4): " + order3.equals(order4));
        System.out.println("order3.equals(order5): " + order3.equals(order5));
        System.out.println("order4.equals(order5): " + order4.equals(order5));
    }
}