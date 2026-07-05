package letsCode;

import java.util.Scanner;

public class DecodeString {

    public static String decode(String encoded) {
        StringBuilder decoded = new StringBuilder();

        // Traverse encoded string from last char to first
        for (int i = encoded.length() - 1; i >= 0; i--) {
            char ch = encoded.charAt(i);
            int mid = decoded.length() / 2; // middle index
            decoded.insert(mid, ch); // insert character back at middle
        }

        return decoded.toString();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String encoded = sc.nextLine().trim();
        sc.close();

        String result = decode(encoded);
        System.out.println(result);
    }
}
