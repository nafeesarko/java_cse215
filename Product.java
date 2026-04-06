
package online.shopping.cart.system;

class Product {

    String name;
    double price;

    Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    void displayProduct() {
        System.out.println("Product: " + name);
        System.out.println("Price: $" + price);
    }
}