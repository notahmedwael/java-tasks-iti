public class ExceptionThrower {
    public void lessThanThreshold (Number value, Number threshold) throws MyCustomException{
        if(value.doubleValue() < threshold.doubleValue()){
            throw new MyCustomException(
                value + " is less than threshold " + threshold + 
                " (value: " + value.doubleValue() + 
                ", threshold: " + threshold.doubleValue() + ")"
            );
        }

        System.out.println("True => " + value + " is greater than threshold " +  threshold);
    }

    public void isPositive(Number value) throws MyCustomException{

        if(value.doubleValue() < 0){
            throw new MyCustomException(
                    value + " is less than or equal to zero"
            );
        }
        System.out.println("True => " + value + " is greater than or equal to zero");
    }

    public void isNegative(Number value) throws MyCustomException{
        if(value.doubleValue() > 0){
            throw new MyCustomException(
                    value + " is greater than or equal to zero"
            );
        }
        System.out.println("True => " + value + " is smaller than or equal to zero");
    }

}
