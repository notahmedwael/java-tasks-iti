public class Main {
    public static void main(String args[]){
        int[] nums = new int [1000];
        for(int i = 0; i < nums.length; i++){
            nums[i] = (int) (Math.random() * 10000); // Random number between 0, 9999
        }
        int min = nums[0];
        int max = nums[0];

        long startTime = System.nanoTime();

        for(int i = 0; i < nums.length; i++){
            if(min > nums[i]){
                min = nums[i];
            }
            if(max < nums[i]){
                max = nums[i];
            }
        }
        long endTime = System.nanoTime();

        System.out.println("Minimum value: " + min);
        System.out.println("Maximum value: " + max);
        System.out.println("Running time (nano seconds): " + (endTime - startTime));
    }
}
