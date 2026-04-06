
package online.shopping.cart.system;

import java.util.ArrayList;

class ShoppingCart {

    ArrayList<CartItem> items = new ArrayList<>();

    void addItem(Product product, int quantity) {
        CartItem item = new CartItem(product, quantity);
        items.add(item);
    }

    void displayCart() {

        double total = 0;

        System.out.println("\nShopping Cart:");

        for (CartItem item : items) {
            item.displayItem();
            total += item.getTotalPrice();
        }

        System.out.println("Total Price: $" + total);
    }
}