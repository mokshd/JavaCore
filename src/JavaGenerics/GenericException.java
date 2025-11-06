package JavaGenerics;

public class GenericException extends Exception {

    // Generic method inside exception class
    public <T> void logException(T value) {
        System.out.println("Data: " + value);
    }

    public static void main(String[] args) {
        try {
            throw new GenericException();
        } catch (GenericException e) {
            e.logException("Happy Doing"); // using generic method with String
            e.logException(1234);          // using generic method with Integer
        }
    }
}
