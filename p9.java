import java.util.Scanner;

class NumberConversion1 {
    static String toBinary(int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 31; i >= 0; i--) {
            int bit = (n >> i) & 1;
            if (sb.length() > 0 || bit == 1) sb.append(bit);
        }
        return sb.length() == 0 ? "0" : sb.toString();
    }

    static String toOctal(int n) {
        if (n == 0) return "";
        return toOctal(n / 8) + (n % 8);
    }

    static String toHex(int n) {
        if (n == 0) return "";
        int rem = n % 16;
        char digit = (rem < 10) ? (char)('0' + rem) : (char)('A' + rem - 10);
        return toHex(n / 16) + digit;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        System.out.println("Given Number :" + n);
        System.out.println("Binary equivalent :" + toBinary(n));
        System.out.println("Octal equivalent :" + (n == 0 ? "0" : toOctal(n)));
        System.out.println("Hexadecimal equivalent :" + (n == 0 ? "0" : toHex(n)));
    }
}
