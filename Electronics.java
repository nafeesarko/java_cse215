
package online.shopping.cart.system;

class Electronics extends Product {

    int warranty;

    Electronics(String name, double price, int warranty) {
        super(name, price);
        this.warranty = warranty;
    }

    void displayProduct() {
        super.displayProduct();
        System.out.println("Warranty: " + warranty + " years");
    }
}