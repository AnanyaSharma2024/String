package strings;

public class basics {
    public static void main(String[] args) {
        String s1 = "hello";
        String s2 = "hello";
        String s3 = new String("hello");
        String s4 = new String("hello");
        System.out.println(s1 == s2); // true, same reference in string pool
        System.out.println(s1 == s3); // false, different references
        System.out.println(s3 == s4); // false, different references
        System.out.println(s1.equals(s3)); // true, same content //EQUALS CONTENT CHECK KRTA HAI 
        String s = s1 + " world"; // new string is created in heap memory // concatenation
        s2 = s2 + " world"; // new string is created in heap memory // concatenation
        // the difference between s2 and s is that s2 is re-assigned to a new string that meeans s2 ka reference change ho gya hoga
        // but s is a new string created and assigned to a new variable s
        System.out.println(s); // hello world
        System.out.println(s2); // hello world
        String s5 = "hello" + "world";
        System.out.println(s5); // helloworld, compiler optimizes this to a single string in the string pool
        System.out.println("hello" + 10 + 20 + "world"); // hello1020world, left to right evaluation
        System.out.println("hello" + (10 + 20) + "world"); // hello30world, parentheses change the order of evaluation
        System.out.println(10 + 20 + "hello" + 10 + 20); // 30hello1020, left to right evaluation
        System.out.println(s1.length()); // 5, length of the string ye METHOD hota hai
        int arr[] = {1, 2, 3};
        System.out.println(arr.length); // 3, length of the array yeh VARIABLE hota hai
        System.out.println(s1.substring(0, 3)); // hel, substring from index
        System.out.println(s1.charAt(0)); // h, character at index 0
    }
    // ye METHOD HAI JO DO STRINGS KO COMPARE KARTA HAI CONTENT KE BASIS PE
    // yeh manually implement kiya hai equals method ko
    public static boolean equals(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        for (int i = 0; i < s1.length(); i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return false;
            }
        }
        return true;
    }
    // yeh METHOD HAI JO DO STRINGS KO LEXICOGRAPHICAL ORDER MEIN COMPARE KARTA HAI
    // yeh manually implement kiya hai compareTo method ko
    public static int lexicographicalOrder(String s1, String s2) {
        int len = Math.min(s1.length(), s2.length());
        for (int i = 0; i < len; i++) {
            if (s1.charAt(i) != s2.charAt(i)) {
                return s1.charAt(i) - s2.charAt(i);
            }
        }
        return s1.length() - s2.length();
    }
    // yeh METHOD HAI JO CHECK KARTA HAI KI STRING PALINDROME HAI YA NAHI
    // yeh manually implement kiya hai isPalindrome method ko
    public static int isPalindrome(String s) {
        int left = 0, right = s.length() - 1;
        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return 0; // not a palindrome
            }
            left++;
            right--;
        }
        return 1; // is a palindrome
    }
    // yeh METHOD HAI JO CHECK KARTA HAI KI EK STRING DOosre STRING MEIN AS A SUBSTRING HAI YA NAHI
    // yeh manually implement kiya hai substring method ko
    public static int substring(String s, String part) {
        int n = s.length();
        int m = part.length();
        for (int i = 0; i <= n - m; i++) {
            int j;
            for (j = 0; j < m; j++) {
                if (s.charAt(i + j) != part.charAt(j)) {
                    break;
                }
            }
            if (j == m) {
                return i; // substring found at index i
            }
        }
        return -1; // substring not found
    }
    
    public static void printAll(String s){
        int n = s.length();
        for(int i=1;i<n;i++){
            for(int j=i;j<=n;j++){
                int k = j - i;
                System.out.println(s.substring(i,j));
            }
        }
    }

}
