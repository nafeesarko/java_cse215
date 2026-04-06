
package online.shopping.cart.system;

public class Main {

    public static void main(String[] args) {

        Electronics laptop = new Electronics("Laptop", 900, 2);
        Electronics phone = new Electronics("Smartphone", 600, 1);

        Clothing shirt = new Clothing("T-Shirt", 30, "M");
        Clothing jacket = new Clothing("Jacket", 80, "L");

        ShoppingCart cart = new ShoppingCart();

        cart.addItem(laptop, 1);
        cart.addItem(phone, 2);
        cart.addItem(shirt, 3);
        cart.addItem(jacket, 1);

        cart.displayCart();
    }
}
