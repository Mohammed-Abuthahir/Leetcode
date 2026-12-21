// 4148. Total Character Score
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class calculateScore{
    public static int calculateScore(String word, String chars, int[] limits){
        HashMap<Character, Integer> map = new HashMap<>();
        for(char c : word.toCharArray()){
            map.put(c, map.getOrDefault(c, 0) + 1);
        }
        int sum = 0; int i = 0;
        for(char c : chars.toCharArray()){
            if(map.containsKey(c)){
                int min = Math.min(map.get(c), limit[i]);
                sum = sum + min;
            }
            i++;
        }
        return sum;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the String 1 : ");
        String s1 = scan.next();
        System.out.println("Enter the String 2 : ");
        String s2 = scan.next();
        System.out.println("Enter the Size : ");
        int n = scan.nextInt();
        System.out.println("Enter the Arrays : ");
        int[] nums = new int[n];
        for(int i = 0;i < nums.length; i++){
            nums[i] = scan.nextInt();
        }
        int result = calculateScore(s1, s2, nums);
        System.out.println(result);
    }
}