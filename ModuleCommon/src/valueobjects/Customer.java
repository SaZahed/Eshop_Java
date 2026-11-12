package valueobjects;

public class Customer extends User {
    // specific attributes
    private Address address;
    private ShoppingCart shoppingCart;

    public Customer(int userID, String name, String password, Address address){
        super(userID, name, password);
        this.address = address;
        this.shoppingCart = new ShoppingCart();
    }
    public Address getAddress(){
        return address;
    }
    public ShoppingCart getShoppingCart(){
        return shoppingCart;
    }
//    public void stockOut(int itemID, int quantity, ItemManager itemManager ) {
//        Item item = itemManager.getItemByID(itemID);
//        if (item != null) {
//            item.stockOut(quantity, getName());
//        } else {
//            System.out.println("Artikel nicht gefunden.");
//        }
//    }
@Override
   public String toString() {
        return "Customer{Name:" + name + "\n" + "address=" + address + "\n" + ", shoppingCart=" + shoppingCart + '}';}
}