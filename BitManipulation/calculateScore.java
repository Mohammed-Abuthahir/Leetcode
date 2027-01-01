// 4092. Binary Digit Score
import java.util.*;
import java.util.Arrays;
import java.util.Scanner;
class calculateScore{
    public static int calculateScore(int a , int b){
        int num1 = Integer.bitCount(a);
        int num2 = Integer.bitCount(b);
        return num1 >= num2 ? num1 * num2 : num2 / num1;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the A : ");
        int a = scan.nextInt();
        System.out.println("Enter the B : ");
        int b = scan.nextInt();
        int result = calculateScore(a, b);
        System.out.println(result);
    }
}