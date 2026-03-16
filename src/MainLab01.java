import java.util.Scanner;

public class MainLab01 {
    public static void main(String[] args) {
        MainLab01 ps = new MainLab01();
        ps.j005(); // 여기서 호출해서요!!
    }

    void j000() {
        // 변수 선언 !
        int int_a = 0; // Java에서는 초기값 항상 0 으로 설정되어 있긴 함.
        float float_a = 0.0f;
        double double_a = 0.0; // 교수님 선호.
        String string_a = "a"; // String의 초기값 : null
        char char_a = 'a'; // Java에서 char은 int로 강제 형 변환 가능
        boolean boolean_a = false; // 초기값 false
    }

    void j001() {
        // 여기 있는 내용들이 실행됩니다!
        int height, weight;
        double bmi;
        Scanner sc = new Scanner(System.in); // Scanner : 외부에서 입력한 값 받아주는 거. import Scanner 필요
        height = sc.nextInt();
        weight = sc.nextInt();

        bmi = weight / (height * 0.01 * height * 0.01);

        System.out.println("BMI = " + bmi);
    }

    void j002() {
        double c_degree = 0.0;
        double f_degree = 0.0;

        Scanner sc = new Scanner(System.in);
        c_degree = sc.nextDouble();
        f_degree = c_degree * 1.8 + 32;

        System.out.println("F = " + f_degree);
    }

    void j005() {
        // 2월은 28로 가정
        // 1 3 5 7 8 10 12 : 31일
        // 4 6 9 11 : 30일

        int month, day;
        int day_count;
        Scanner sc = new Scanner(System.in);
        month = sc.nextInt();
        day = sc.nextInt();
        day_count = 0;

        for (int i = 1; i < month; i++) {
            day_count += calMonthDays(i);
        }
        day_count += day;
        System.out.println("Day count = " + day_count);
    }

    int calMonthDays(int month) {
        int days = 0;
        switch (month) {
            case 2: days = 28; break;
            case 4:
            case 6:
            case 9:
            case 11:
                days = 30; break;
            default: days = 31; break;

        }
        return days;
    }
}
