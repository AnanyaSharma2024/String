package strings;

public class substring {
    public static void main(String[] args) {
        //CHECK IF SUBSTRING IS PRESENT IN A STRING
        String str = "Hello, welcome to the world of Java programming.";
        String substr = "Java";
        if (str.contains(substr)) {
            System.out.println("The substring \"" + substr + "\" is present in the string.");
        } else {
            System.out.println("The substring \"" + substr + "\" is not present in the string.");
        }
        //MANUAL CHECK USING NESTED LOOPS
        String str2 = "Hello, welcome to the world of Java programming.";
        String substr2 = "Java";
        boolean found = false;
        for (int i = 0; i <= str2.length() - substr2.length(); i++) {
            int j;
            for (j = 0; j < substr2.length(); j++) {
                if (str2.charAt(i + j) != substr2.charAt(j)) {
                    break;
                }
            }
            if (j == substr2.length()) {
                found = true;
                break;
            }
        }
    }
}
