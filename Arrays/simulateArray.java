// 4134. K-Step Array Simulation
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class simulateArray{
    public static int[] simulateArray(int[] nums, int k){
       int n = nums.length;
        while(k != 0){
            int[] arr = new int[n];
            for(int i = 0;i < nums.length; i++){
                int increment = 0; int decrement = 0;
                if(i > 0 && nums[i] > nums[i - 1]) increment = 1;
                if(i < n - 1 && nums[i] <= nums[i + 1]) decrement = -1;
                arr[i] = nums[i] + increment + decrement;
            }
            nums = arr;
            k--;
        }
        return nums;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the Size : ");
        int n = scan.nextInt();
        System.out.println("Enter the Arrays : ");
        int[] nums = new int[n];
        for(int i = 0;i < nums.length; i++){
            nums[i] = scan.nextInt();
        }
        System.out.println("Enter the K : ");
        int k = scan.nextInt();
        int[] result = simulateArray(nums, k);
        System.out.println(Arrays.toString(result));
    }
}