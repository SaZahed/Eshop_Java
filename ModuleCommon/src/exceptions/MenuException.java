package exceptions;

public class MenuException extends Exception {
    public MenuException() {
        super("Fehler beim Einwählen im Menü! Bitte nur gültige Zahlen eingeben");
    }
    public String getMessage() {
        // Rückgabe der Nachricht
        return super.getMessage();
    }
}

