// 4106. Find Mismatched Segments Between Two Strings
import java.util.*;
import java.util.Scanner;
import java.util.Arrays;
class findMismatchSegments{
    public static List<List<String>> findMatch(String s1, String s2){
        List<List<String>> res = new ArrayList<>();
        StringBuilder sb1 = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        List<String> list = new ArrayList<>();
        for(int i = 0;i < s1.length(); i++){
            if(s1.charAt(i) != s2.charAt(i)){
                sb1.append(s1.charAt(i));
                sb2.append(s2.charAt(i));
            }
            else if(s1.charAt(i) == s2.charAt(i)  &&!sb1.isEmpty() && !sb2.isEmpty()){
                    list.add(sb1.toString());
                    list.add(sb2.toString());
                    res.add(new ArrayList<>(list));
                    sb1.setLength(0);
                    sb2.setLength(0);
                    list.clear();
            }
        }
        if(s1.charAt(s1.length() - 1) != s2.charAt(s2.length() - 1)){
            list.add(sb1.toString());
            list.add(sb2.toString());
            res.add(new ArrayList<>(list));
            sb1.setLength(0);
            sb2.setLength(0);
        }
        return res;
    }
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter the String 1 : ");
        String s1 = scan.nextLine();
        System.out.println("Enter the String 2 : ");
        String s2 = scan.nextLine();
        List<List<String>> result = findMismatch(s1, s2);
        System.out.println(result);
    }
}