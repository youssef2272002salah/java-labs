package myexception;

public class ExceptionMethods {

    // Method 1
    public void method1(int age) throws MyCustomException {

        if (age < 18) {
            throw new MyCustomException("Age must be 18 or older.");
        }

        System.out.println("Method1: Age is valid.");
    }

    // Method 2
    public void method2(int number) throws MyCustomException {

        if (number < 0) {
            throw new MyCustomException("Number cannot be negative.");
        }

        System.out.println("Method2: Number is valid.");
    }

    // Method 3
    public void method3(String name) throws MyCustomException {

        if (name == null || name.isEmpty()) {
            throw new MyCustomException("Name cannot be empty.");
        }

        System.out.println("Method3: Name is valid.");
    }
}
