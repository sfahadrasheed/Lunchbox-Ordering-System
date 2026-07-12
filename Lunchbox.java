public class Lunchbox {

    private String customerName;
    private String mainItem;
    private int quantity;
    private double price;
    private boolean isDelivered;

    //  constructor
    
    

    public Lunchbox(String customerName, String mainItem, int quantity, double price) {
        this.customerName = customerName;
        this.mainItem = mainItem;
        this.quantity = quantity;
        this.price = price;
        this.isDelivered = false;
    }

    public Lunchbox() {
        this.isDelivered = false;
      }

    // getters are starting
    public String getCustomerName() {
        return this.customerName;
    }
    public String getMainItem() {
        return this.mainItem;
    }
    public int getQuantity() {
        return this.quantity;
    }
    public double getPrice() {
        return this.price;
    }
    public boolean isDelivered() {
        return this.isDelivered;
    }
    // setters
    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public void setMainItem(String mainItem) {
        this.mainItem = mainItem;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDelivered(boolean isDelivered) {
        this.isDelivered = isDelivered;
    }

    // calculate total cost
    public double calculateCost() {
        return this.price * this.quantity;
    }

    public void markDelivered() {
        this.isDelivered = true;
    }

    // displaying order
    public void displayOrder() {
        System.out.printf( "Customer: %s  Item: %s, Qty: %d, Total: $%.2f,  Delivered: %b%n",
            this.customerName, this.mainItem, this.quantity, this.calculateCost(),this.isDelivered);
    }
}