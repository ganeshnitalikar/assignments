import java.util.Scanner;
import java.util.Arrays;

class StudentSort1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] names = new String[10];
        int count = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < count; i++) {
            names[i] = sc.nextLine();
        }
        Arrays.sort(names, 0, count);
        for (int i = 0; i < count; i++) {
            System.out.println(names[i]);
        }
    }
}
