import java.util.Scanner;

public class test1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("첫 번째 사람 이름 : ");
        String name1 = sc.next();
        System.out.print("두 번째 사람 이름 : ");
        String name2 = sc.next();
        System.out.print("세 번째 사람 이름 : ");
        String name3 = sc.next();


        System.out.print("거리 : ");
        int km = sc.nextInt();

        int answer = km * 3;



        System.out.println("규민과 철수와 민영이 있다.");
        System.out.println("셋의 집은 각각" + km +"km마다 떨어져 있는 거리에 존재한다.");
        System.out.println("세 명의 집을 차례대로 방문하려면 몇 km를 걸어가야 하는가.");
        System.out.print("답 : ");
        int answer1 = sc.nextInt();

        if (answer1 == answer) {
            System.out.print("정답 입니다.");
        } else {
            System.out.print("오답 입니다.");
        }

    }
}
