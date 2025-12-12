public class Main {
    public static void main (String[] args){
        ExceptionThrower thrower = new ExceptionThrower();

        try {
        thrower.lessThanThreshold(3, 5);
        }catch (MyCustomException e){
            System.out.println(e.getMessage());
        }
        finally{
            System.out.println("finally block from method lessThanThreshold \n");
        }

        try{
            thrower.isPositive(10);
        }catch (MyCustomException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("finally block from method isPositive \n");
        }

        try {
            thrower.isNegative(-20);
        }catch (MyCustomException e){
            System.out.println(e.getMessage());
        }finally {
            System.out.println("finally block from method isNegative \b");
        }
    }
}
