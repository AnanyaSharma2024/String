package strings;
import java.util.Scanner;

public class reverseWords {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        System.out.println(reverseWords(s));
    }
    public static String reverseWords(String s) {
        s = s.trim(); // remove leading and trailing spaces
        String[] words = s.split(" +");// split by spaces why? because multiple spaces can be there
        StringBuilder sb = new StringBuilder();

        //reverse loop
        for (int i = words.length - 1; i >= 0; i--) {
            //append means add to the string builder in the end
            sb.append(words[i]);// append the word
            // append space if not the last word
            if (i != 0) {
                sb.append(" ");// append space
            }
        }
        return sb.toString();// convert StringBuilder to String and return because return type is String
    }
}
