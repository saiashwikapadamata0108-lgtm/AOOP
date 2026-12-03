
interface Payment {
    void pay(double amount);
}

class CreditCardPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using Credit Card");
    }
}

class UPIPayment implements Payment {
    @Override
    public void pay(double amount) {
        System.out.println("Paid Rs." + amount + " using UPI");
    }
}
class Product {
    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class ShoppingCart {
    private final Product product;

    ShoppingCart(Product product) {
        this.product = product;
    }

    double getTotal() {
        return product.price;
    }

    void showCart() {
        System.out.println("Product: " + product.name);
        System.out.println("Price: Rs." + getTotal());
    }
}

class OrderService {
    void placeOrder(ShoppingCart cart, Payment payment) {
        cart.showCart();
        payment.pay(cart.getTotal());
        System.out.println("Order placed successfully!");
    }
}

public class ECommercePlatform {
    public static void main(String[] args) {
        Product p = new Product("Laptop", 55000);
        ShoppingCart cart = new ShoppingCart(p);

        OrderService order = new OrderService();
        order.placeOrder(cart, new UPIPayment());

        System.out.println();

        order.placeOrder(cart, new CreditCardPayment());
    }
}
