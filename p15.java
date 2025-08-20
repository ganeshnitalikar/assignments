//   Input a string from the user. Count        occurrences (case insensitive) of
// each alphabet in the string.
// Sample output:
// Input: Welcome to SunBeam.
// Output:
// A : 1
// B : 1
// C : 1
// E : 3
// L : 1
// M : 2
// N : 1
// O : 2
// S : 1
// T : 1
// U : 1
// W : 1

import java.util.Scanner;

class CountLettersArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine().toUpperCase();
        int[] count = new int[26];
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch >= 'A' && ch <= 'Z') {
                count[ch - 'A']++;
            }
        }
        for (int i = 0; i < 26; i++) {
            if (count[i] > 0) {
                System.out.println((char)(i + 'A') + " : " + count[i]);
            }
        }
    }
}
