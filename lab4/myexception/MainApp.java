package myexception;

public class MainApp {

    public static void main(String[] args) {

        ExceptionMethods obj = new ExceptionMethods();

        try {

            // the first one will error only
         //   obj.method1(15);      
            obj.method2(-5);      
            obj.method3("");      

        } catch (MyCustomException e) {

            System.out.println("Exception caught: " + e.getMessage());

        } finally {
            // will be excuted even error is detected 
            System.out.println("Finally block executed.");
        }
    }
}
