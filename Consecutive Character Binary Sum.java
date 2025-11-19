// Question:

// The program must accept a string S containing only alphabets as the input. The program must replace all the consecutive occurrences of the alphabets (ignoring case) with 1s and all the remaining alphabets with 0s.
// Finally, the program must print the decimal equivalent of S by considering it as a binary representation.

// Boundary Condition(s):
// 1 <= Length of S <= 50

// Input Format:
// The first line contains S.

// Output Format:
// The first line contains an integer value based on the given conditions.

// Test Case 1:

// Input:
// oops

// Expected Output:
// 12

// Test Case 2:

// Input:
// Aab BCcdeEeg

// Expected Output:
// 2030

import java.util.Scanner;
import java.math.BigInteger;

public class ConsecutiveCharsToBinary {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine().replaceAll("\\s+", "").toLowerCase();

        StringBuilder binary = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            boolean isConsecutive = false;

            // Check previous
            if (i > 0 && s.charAt(i) == s.charAt(i - 1)) {
                isConsecutive = true;
            }

            // Check next
            if (i < s.length() - 1 && s.charAt(i) == s.charAt(i + 1)) {
                isConsecutive = true;
            }

            binary.append(isConsecutive ? '1' : '0');
        }

        // Use BigInteger to parse possibly large binary strings
        if (binary.length() == 0) {
            System.out.println(0);
        } else {
            BigInteger decimal = new BigInteger(binary.toString(), 2);
            System.out.println(decimal.toString());
        }
    }
}
