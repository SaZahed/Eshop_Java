package exceptions;

public class ShoppingCartIsEmpty extends Exception{

    public ShoppingCartIsEmpty() {
        super("Ihr Wahrenkorb ist leer!");
    }

}
