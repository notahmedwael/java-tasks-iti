class Main{
public static void main(String args[]){
    if(args.length >= 1){
        for(int i = 0; i < args.length; i++){
            int value = Integer.parseInt(args[i]);
            if(value >= 10){
            System.out.println("arg[" + i + "]: " + args[i]);
            }else{
                System.err.println("Smaller than 10");
            }
        }
    }
    else{
        System.out.println("No args provided, Goodbye");
    }
}
}