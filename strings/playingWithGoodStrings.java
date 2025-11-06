package javaLectures.strings;

import java.util.Scanner;

public class playingWithGoodStrings {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String s = in.nextLine();
        System.out.println(longestlength(s)); 
    }

    public static int longestlength(String s) {
        int ans = 0; // to store the max length of good string
        int c = 0;   // to store the current length of good string

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (isVowel(ch)) {
                c++; // increment the current length 
            } else {
                ans = Math.max(ans, c); // update max if needed
                c = 0; // reset current length
            }
        }

        // Check after loop in case string ends with vowels
        ans = Math.max(ans, c);
        return ans;
    }

    public static boolean isVowel(char ch) {
        ch = Character.toLowerCase(ch);
        return (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u');
    }
}
