package exceptions;

public class ItemExistsAlreadyException extends Exception{
    public ItemExistsAlreadyException(int itemID) {
        super("Der Artikel mit der ID " + itemID + " existiert bereits!");
    }
    public String getMessage() {
        // Rückgabe der Nachricht
        return super.getMessage();
    }
}