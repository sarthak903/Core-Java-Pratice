package Product;

public class ProductMain {
    static void main(String[] args) {
        Product product = new Product("Laptop",101,50000,0);
        product.displayDetails();
        product.addStock(2);
        System.out.println("After Adding  products in Stock -\nAvaliable Quantity :" +product.getQuantity()+"\n");
        product.sellProduct(5);
        System.out.println("After selling Products -\nAvaliable Quantity :" + product.getQuantity());



        System.out.println("\nFinal Inventory Value : " + product.calculateInventoryValue());
    }
}
