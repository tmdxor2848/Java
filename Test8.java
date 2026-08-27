import java.util.Scanner;

public class Test8 {
//   [문제 출제1: 이름은 입력할 수 있게 할 것.]
//   [문제 출제2: 각각의 이름에 점수를 입력받을 수 있게 할 것.] -> 영희의 점수 :
//   [문제 출제3: 예시) 1번을 누르면 규민, 2번을 누르면 민영을 선택할 수 있게 하고, 그 둘의 점수를 각각 비교하게 할 것.]
//   [문제 출제3: 입력받은 점수를 토대로 점수를 각각 비교하여, 규민이 크면 규민이 큽니다. 라는 문장이 뜨게 할 것.]
//   규민과 민영과 철수와 영희가 있다.
//   규민은 점수를 ?를 받았고,
//   민영은 점수를 ?를 받았고,
//   철수는 점수를 ?를 받았고,
//   영희는 점수를 ?를 받았다.
//   다음 중 누구와 비교해도 누가 누구보다 큰 점수를 받았는지 쓸 수 있도록 해보아라.
//
//   첫 번째 사람 이름 : 경민
//   경민이 받은 점수 입력 : 100
//   두 번째 사람 이름 : 홍길동
//   홍길동이 받은 점수 입력 : 90
//   세 번째 사람 이름 : 철수
//   철수가 받은 점수 입력 : 80
//   네 번째 사람 이름 : 영희
//   영희가 받은 점수 입력 : 70
//   1.경민
//   2.홍길동
//   3.철수
//   4.영희
//   5.종료
//   누구와 누구를 대조하시겠습니까?
//   첫 번째 사람 입력 : 1
//   두 번째 사람 입력 : 3
//   시스템 : 경민의 점수가 철수의 점수보다 더 큽니다!
//   1.경민
//   2.홍길동
//   3.철수
//   4.영희
//   5. 종료.
//   누구와 누구를 대조하시겠습니까?
//   첫 번째 사람 입력 : 3
//   두 번째 사람 입력 : 1
//   시스템 : 경민의 점수가 철수의 점수보다 더 큽니다!
//   종료는
//   첫 번째 사람 입력 : 5
//   두 번째 사람 입력 : 5
//   처럼 둘 다 5번을 누른 경우 나타난다.
//   만약, 둘 중 하나라도 5번이 아니라면
//   잘못된 입력입니다! 라는 말이 나타나야 한다.
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        System.out.print("첫 번째 사람 이름 : ");
        String name1 = sc.next();
        System.out.print(name1 + "이 받은 점수 입력 : ");
        int score1 = sc.nextInt();

        System.out.print("두 번째 사람 이름 : ");
        String name2 = sc.next();
        System.out.print(name2 + "이 받은 점수 입력 : ");
        int score2 = sc.nextInt();

        System.out.print("세 번째 사람 이름 : ");
        String name3 = sc.next();
        System.out.print(name3 + "이 받은 점수 입력 : ");
        int score3 = sc.nextInt();

        System.out.print("네 번째 사람 이름 : ");
        String name4 = sc.next();
        System.out.print(name4 + "이 받은 점수 입력 : ");
        int score4 = sc.nextInt();

        while (true) {
            System.out.println("1. " + name1);
            System.out.println("2. " + name2);
            System.out.println("3. " + name3);
            System.out.println("4. " + name4);
            System.out.println("5. 종료");


            System.out.println("누구와 누구를 대조하시겠습니까?");

            System.out.println("첫번째 사람 입력 : ");
            int select1 = sc.nextInt();
            System.out.println("두번째 사람 입력 : ");
            int select2 = sc.nextInt();

            if (select1 == 5 && select2 == 5) {
                System.out.println("종료 합니다.");
                break;
            }

            if (select1 == 5 || select2 == 5) {
                System.out.println("잘못된 입력입니다!");
                continue;
            }

            if (select1 == select2) {
                System.out.println("같은 사람입니다!");
                continue;
            }

            if (select1 < 1 || select1 > 4 || select2 < 1 || select2 > 4) {
                System.out.println("잘못된 입력입니다!");
                continue;
            }

            String first = "";
            String second = "";

            int first1 = 0;
            int second1 = 0;

            if (select1 == 1) {
                first = name1;
                first1 = score1;
            } else if (select1 == 2) {
                first = name2;
                first1 = score2;
            } else if (select1 == 3) {
                first = name3;
                first1 = score3;
            } else if (select1 == 4) {
                first = name4;
                first1 = score4;
            }

            if (select2 == 1) {
                second = name1;
                second1 = score1;
            } else if (select2 == 2) {
                second = name2;
                second1 = score2;
            } else if (select2 == 3) {
                second = name3;
                second1 = score3;
            } else if (select2 == 4) {
                second = name4;
                second1 = score4;
            }

            if (first1 > second1) {
                System.out.println("시스템 : " + first + "의 점수가 " + second + "의 점수보다 더 큽니다.");
            } else if (first1 < second1) {
                System.out.println("시스템 : " + second + "의 점수가 " + first + "의 점수보다 더 큽니다.");
            } else {
                System.out.println("시스템 : " + first + "의 점수와 " + second + "의 점수는 같습니다.");
            }
        }



    }
}
