package strings;

public class conversion {
    public static void main(String[] args) {
        String s = "123";
        //sirf 9 digit tk kr sakte h parse integer
        int num = Integer.parseInt(s); // string to integer conversion
        System.out.println(num + 10); // 133
        String s2 = String.valueOf(num); // integer to string conversion
        System.out.println(s2 + 10); // 12310
        int arr[] = {1, 2, 3};
        String arrStr = arrToString(arr); // array to string conversion
        System.out.println(arrStr); // [1, 2, 3]
    }
}
