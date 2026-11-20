package valueobjects;

import java.util.Date;

public class Log {
    private  int userID;
    private String userName;
    private Date date;
    private int quantity;
    private int itemID;

    public Log(int userID, String userName, Date date, int quantity, int itemID) {
        this.userID = userID;
        this.userName = userName;
        this.date = date;
        this.quantity = quantity;
        this.itemID = itemID;
    }

    public int getUserID() {
        return userID;
    }
    public String getUserName(){
        return userName;
    }

    public Date getDate() {
        return date;
    }
    public int getQuantity() {
        return quantity;
    }
    public int getLogItemID(){
        return itemID;
    }
    public String toString() {
        return "Log:" + "BenutzerID=" + userID+ "|" + "Benutzername= " + userName + "|"+  "date=" + date + "|"+
                ", quantity=" + quantity + "|" +
                ", item='" + itemID;
    }
}