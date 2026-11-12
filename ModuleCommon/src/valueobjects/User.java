package valueobjects;


//Oberklasse
public class User {
    protected int userID;
    protected String name;
    protected String password;//muss private

    public User(int userID, String name, String password) {
        this.userID = userID;
        this.name = name;
        this.password = password;
    }
    //Getter
    public String getUserName() {
        return name;
    }
    public int getUserID(){
    return userID;
    }
    public String getUserPassword() {
        return password;
    }

    //Setter
    public void setUserName(String name){
        this.name = name;
    }

    public String toString(){
        return "UserID:" + userID + "\n" + "Name:" + name + "\n" + "Password:" + password;
   }
}
