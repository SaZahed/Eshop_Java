package valueobjects;

import java.util.Date;

public class Bill {
    private Customer customer;
    private Date date;
    private String paidItems;
    private float totalPrice;

    public Bill(Customer customer, Date date) {
        this.customer = customer;
        this.date = date;
        this.paidItems = paidItems;
        this.totalPrice = totalPrice;
    }

    public Bill(Customer customer, Date date, String paidItems, float totalPrice) {
    }

    public Customer getCustomer() {
        return customer;
    }
    //Setter
    public void setCustomer(Customer customer){
        this.customer = customer;
    }

    public void setPaidItems(String paidItems) {
        this.paidItems = paidItems;
    }
    public void setTotalPrice(float totalPrice){
        this.totalPrice=totalPrice;
    }
    public String toString(){
        return "Customer:" + customer + "\n" + "Date" + date + "\n" +
                "Paid items:" + paidItems + "\n" +
                "Total price:" + totalPrice;
    }
}
