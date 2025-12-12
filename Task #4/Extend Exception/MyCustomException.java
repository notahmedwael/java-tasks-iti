public class MyCustomException extends Exception{
    public MyCustomException(){
        super("Custom Exception Occurred");
    }

    public MyCustomException(String message){
        super("Custom Exception with one parameter in constructor: " + message);
    }

    public MyCustomException(String message, Throwable cause){
        super("Custom Exception with two parameters in constructor: " + message, cause);
    }
}
