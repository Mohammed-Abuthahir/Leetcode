// 168. Excel Sheet Column Title
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class convertToTitle{
    public static String convertToTitle(int n){
        StringBuilder ans = new StringBuilder();
        while(n > 0){
            n--;
            ans.append((char) (((n) % 26) + 'A'));
            n = n / 26;
        }
        return ans.reverse().toString();
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the ColumnNumber : ");
        int n = scan.nextInt();
        String result = convertToTitle(n);
        System.out.println(result);
    }
}