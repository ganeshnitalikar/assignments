import java.util.Scanner;

class StudentGradeSwitch {
    static String findGrade(int avg) {
        switch (avg / 10) {
            case 10:
            case 9: return "Ex";
            case 8: return "A";
            case 7: return "B";
            case 6: return "C";
            default: return "F";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int sum = 0;
        for (int i = 0; i < 5; i++) {
            sum += sc.nextInt();
        }
        int avg = sum / 5;
        System.out.println(findGrade(avg));
    }
}
