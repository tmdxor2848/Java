import java.util.Scanner;

public class test4 {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
//        학점과 점수를 입력받고, 해당 학점과 점수가 정상적인지 알아내는 프로그램을 만들어보시오.
//
//
//        점수 : 100
//        학점 : A
//        올바른 학점입니다. or 올바르지 않은 학점입니다.
//
//        같이 나타나게 한다. 무조건 점수를 먼저 입력받는다.
//
//        A >> 점 100이상
//        B >> 점 90이상
//        C >> 점 80이상
//        D >> 점 70이상
//        E >> 점 60이상
//        F >> 점 50이상
        int score1 = score();
        String grade1 = grade();

        if (check(score1, grade1)) {
            System.out.println("올바른 학점입니다.");
        }else {
            System.out.println("올바르지 않은 학점입니다.");
        }

    }
    public static int score() {

        int score2;
        while (true){
            System.out.print("점수를 입력 하세요 : ");
            score2 =  sc.nextInt();

            if (score2 >=0 && score2 <=100) {
            return score2;
            }
            System.out.println("점수는 0 ~ 100 까지만 입력 가능합니다.");
        }

    }

    public static String grade() {

        String grade2;
        while (true){
            System.out.print("학점을 입력 하세요 : ");

            grade2 =  sc.next().toUpperCase();
            if (grade2.equals("A")||
                    grade2.equals("B")||
                    grade2.equals("C")||
                    grade2.equals("D")||
                    grade2.equals("E")||
                    grade2.equals("F")
            ) {
                return grade2;
            }
            System.out.println("학점은 A ~ F 까지만 입력 가능합니다.");
        }

    }

    public static boolean check(int score, String grade) {
        if(grade.equals("A")) return score >= 100;
        if(grade.equals("B")) return score >= 90 && score < 100;
        if(grade.equals("C")) return score >= 80 && score < 90;
        if(grade.equals("D")) return score >= 70 && score < 80;
        if(grade.equals("E")) return score >= 60 && score < 70;
        if(grade.equals("F")) return score >= 50 && score < 60;

        return false;
    }
}
