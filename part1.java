import java.util.*;

public class part1 {

    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        System.out.println("Please enter the statment you want to give");
        String s = S.nextLine();
        System.out.println(s);
      for(int i = s.length() - 1; i >= 0; i--){
        System.out.print(s.charAt(i));
      }
        System.out.println("Reverse Letter Using String Builder Class");
        String reverse = new StringBuilder(s).reverse().toString();
        System.out.println(reverse);
      
    }
}