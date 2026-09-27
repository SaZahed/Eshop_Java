package valueobjects;

import java.util.*;

public class Item {
    protected String description;
    protected double price;
    protected int itemID;
    protected int stock;
    protected int quantity;
    protected List<Log> log;
public Item(String description, double price,int itemNumber, int stock, int quantity){
    this.description = description;
    this.price = price;
    this.itemID = itemNumber;
    this.stock =stock;
    this.quantity = quantity;
    this.log = new ArrayList<>();
    }

    public String getDescription() {
        return description;
    }

    public double getPrice() {
        return price;
    }

    public int getItemID() {
        return itemID;
    }

    public  int getStock() {
        return stock;
    }

    public int getQuantity() {
          return quantity;
    }

    //Setter
    public void setStock (int stock){
        this.stock = stock;
    }
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }
    public String toString(){
        return "Description: " + description + "\n" +
                "Price: " + price + "\n" +
                "Item ID: " + itemID + "\n" +
                "Stock: " + stock + "\n";
    }
    public void addQuantity(int n) {
        quantity += n;
    }

    //eigene Equals Methode, damit unterscheidung der items geht!
    @Override
    public boolean equals(Object o){
        if(o instanceof Item && ((Item) o).getItemID() == itemID){
            return true;
        }
        return false;
    }
}