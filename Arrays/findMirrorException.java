// 4125. Find the Mirror Exception
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class findMirrorException{
    public static int findMirrorException(int[] nums){
        HashSet<Integer> set = new HashSet<>();
        for(int num : nums) set.add(num);
        for(int num : nums){
            String revword = new StringBuilder(String.valueOf(num)).reverse().toString();
            if(!set.contains(Integer.parseInt(revword))){
                return num;
            }
        }
        return -1;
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
        int result = findMirrorException(nums);
        System.out.println(result);
    }
}