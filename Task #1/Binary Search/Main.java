import java.util.Arrays;

public class Main {
    public static int binarySearch(int[] nums, int target){
        int left = 0;
        int right = nums.length - 1;

        while(left <= right){
            int mid = left + (right - left) / 2;

            if(target == nums[mid]){
                return mid; // return number
            }else if (target > nums[mid]){
                left = mid + 1; // search right half
            }else{
                right = mid - 1; // search left half
            }
        }

        return -1; // not found
    }

    public static void main(String args[]){
        int[] nums = new int [1000];
        for(int i = 0; i < nums.length; i++){
            nums[i] = (int) (Math.random() * 10000); // Random number between 0, 9999
        }
        Arrays.sort(nums);
        int min = nums[0];
        int max = nums[nums.length - 1];

        long startTime = System.nanoTime();

        int minSearch = binarySearch(nums, min);
        int maxSearch = binarySearch(nums, max);
		int targetSearch = binarySearch(nums, 566);

        long endTime = System.nanoTime();

        System.out.println("Minimum value index: " + minSearch);
        System.out.println("Maximum value index: " + maxSearch);
		System.out.println("Target value index: " + targetSearch);
        System.out.println("Running time (nano seconds): " + (endTime - startTime));
    }
}
