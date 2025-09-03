package main.java.errors;

public class NoSaveFoundException extends Exception {
    public NoSaveFoundException(String message) {
        super(message);
    }

    public NoSaveFoundException() {
        super("No save found");
    }
}
