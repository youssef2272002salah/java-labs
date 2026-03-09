package myexception;

// Custom exception class that extends Exception
public class MyCustomException extends Exception {

    public MyCustomException(String message) {
        super(message);
        // System.out.println("MyCustomException created with message: " + message);
    }
}
