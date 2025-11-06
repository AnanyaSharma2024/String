package strings;
import java.util.Scanner;

public class cbnumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Read the size of the string (not used directly but required as input)
        int n = in.nextInt();

        // Read the string of digits
        String s = in.next();

        // Call the function to count maximum CB numbers and print the result
        System.out.println(countCBNumbers(s));
    }

    // Function to count maximum number of non-overlapping CB numbers in string s
    public static int countCBNumbers(String s) {
        int n = s.length();
        boolean[] visited = new boolean[n]; // tracks which digits are used
        int count = 0;

        // Check all substrings from length 1 to n
        for (int length = 1; length <= n; length++) {
            for (int start = 0; start <= n - length; start++) {
                int end = start + length;
                String sub = s.substring(start, end);
                long num = Long.parseLong(sub);

                // If substring forms a CB number and is not overlapping with previous ones
                if (isCBNumber(num) && isValid(visited, start, end)) {
                    count++;
                    markVisited(visited, start, end);
                }
            }
        }
        return count;
    }

    // Check if the number is a CB number according to the given criteria
    public static boolean isCBNumber(long num) {
        if (num == 0 || num == 1) {
            return false;
        }

        int[] cbPrimes = {2, 3, 5, 7, 11, 13, 17, 19, 23, 29};

        // If number is exactly one of the prime CB numbers
        for (int i = 0; i < cbPrimes.length; i++) {
            if (num == cbPrimes[i]) {
                return true;
            }
        }

        // If number is divisible by any prime in the list, it is NOT a CB number
        for (int i = 0; i < cbPrimes.length; i++) {
            if (num % cbPrimes[i] == 0) {
                return false;
            }
        }

        // Otherwise, it is a CB number
        return true;
    }

    // Check if the substring indices are free (not visited/used)
    public static boolean isValid(boolean[] visited, int start, int end) {
        for (int i = start; i < end; i++) {
            if (visited[i]) {
                return false;
            }
        }
        return true;
    }

    // Mark the substring indices as visited to avoid overlap
    public static void markVisited(boolean[] visited, int start, int end) {
        for (int i = start; i < end; i++) {
            visited[i] = true;
        }
    }
}
