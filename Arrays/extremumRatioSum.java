// 4144. Sum of Subarray Extremum Ratios I
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class extremumRatioSum{
    public static double extremumRatio(int[] nums){
        double sum = 0;
       for(int i = 0;i < nums.length; i++){
            for(int j = i;j < nums.length; j++){
                int max = Integer.MIN_VALUE;
                int min = Integer.MAX_VALUE;
                for(int k = i; k <= j; k++){
                    max = Math.max(max, nums[k]);
                    min = Math.min(min, nums[k]);
                }
                sum = sum + ((double) max / min);
            }
       }  
       return sum;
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
        double result = extremumRatio(nums);
        System.out.println(result);
    }
}