package Product;

public class Product {
    private String productName;
    private int productId;
    private double price;
    private int quantity;

    public Product(String productName, int productId, double price, int quantity) {
        this.productName = productName;
       if(price <=0){
           throw new IllegalArgumentException("Price must be greater than 0");
       }
       else {

           this.price = price;
       } if(quantity <=0){
            throw new IllegalArgumentException("Invalid Quantity");
        }else {

            this.quantity = quantity;
        }
        this.productId = productId;
    }
    public void  addStock(int amount){
        if(amount <=0){
            System.out.println("Invalid Amount");
        }else{
           quantity += amount;
        }
    }
    public void sellProduct(int amount){
        if(amount <=0){
            System.out.println("Stock remain Same");
        } else if (amount > quantity) {
            System.out.println("Insufficient Stock");

        }else {
             quantity -= amount;
        }
    }
    public int getQuantity(){


        return quantity;
    }



    public double calculateInventoryValue(){
        return price * quantity;
    }
    public void displayDetails(){
        System.out.println("Product Name :" + productName);
        System.out.println("ProductID :" + productId);
        System.out.println("Price :" + price);
        System.out.println("Available Quantity :" + quantity);
        System.out.println("Inventory Value :" + calculateInventoryValue());





    }



}

