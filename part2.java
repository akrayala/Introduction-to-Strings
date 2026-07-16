import java.util.*;

public class part2 {

    public static void main(String[] args) {
        Scanner S = new Scanner(System.in);
        System.out.println("Please give me your first name,last name and your age");
        String FN = S.nextLine();
        String LN = S.nextLine();
        String A = S.nextLine();
        String Sentence = "MY First Name is " + FN + "MY Last Name is " + LN + "I am  " + A;
        System.out.println(Sentence);
        S.close();


    }
}