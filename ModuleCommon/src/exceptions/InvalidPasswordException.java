package exceptions;

public class InvalidPasswordException extends Exception{
    public InvalidPasswordException() {
        super("Zu langes Passwort:Passwort darf nicht länger als 10 Stellen sein!");
    }
    public String getMessage() {
        // Rückgabe der Nachricht
        return super.getMessage();
    }
}
