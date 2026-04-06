
package online.shopping.cart.system;

class CartItem {

    Product product;
    int quantity;

    CartItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;
    }

    double getTotalPrice() {
        return product.price * quantity;
    }

    void displayItem() {
        System.out.println(product.name + " x " + quantity + " = $" + getTotalPrice());
    }
}