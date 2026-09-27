package exceptions;

public class ItemDoesNotExistException extends Exception{

    public ItemDoesNotExistException(int itemID) {
        super("Der Artikel mit der ID " + itemID + " existiert nicht!");
    }
    public String getMessage() {
        return super.getMessage();
    }

}
