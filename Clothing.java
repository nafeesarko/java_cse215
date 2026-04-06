
package online.shopping.cart.system;

class Clothing extends Product {

    String size;

    Clothing(String name, double price, String size) {
        super(name, price);
        this.size = size;
    }

    void displayProduct() {
        super.displayProduct();
        System.out.println("Size: " + size);
    }
}
