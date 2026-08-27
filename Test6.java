import java.util.Scanner;

public class Test6 {
//    1.타코야키 : 2000원
//2.해물찜   : 7000원
//3.튀김요리 : 5000원
//4.자동차기름:12000원
//5. 종료.
//1번째 손님 선택 : 1
//1번째 손님이 타코야키르 주문하셔서 현재 누적금액 2000원입니다.
//2번째 손님 선택 : 1
//2번째 손님이 타코야키르 주문하셔서 현재 누적금액 4000원입니다.
//3번째 손님 선택 : 5
//3번째 손님이 종료를 누르셔서 프로그램을 종료합니다.
//오늘의 매출은 4000원입니다
    static Scanner sc = new Scanner(System.in);
public static void main(String[] args) {

    int total = 0;
    int customer = 1;

    while (true) {
        System.out.println("1. 타코야끼    : 2000원");
        System.out.println("2. 해물찜      : 7000원");
        System.out.println("3. 튀김요리    : 5000원");
        System.out.println("4. 자동차기름  : 12000원");
        System.out.println("5. 종료");

        System.out.print(customer + "번째 손님 선택 : ");
        int select = sc.nextInt();

        if (select == 1) {
            total += 2000;
            System.out.println(customer + "번째 손님이 타코야끼를 주문하셔서 현재 누적 금액 "
                                + total + "원 입니다.");
        } else if (select == 2) {
            total += 7000;
            System.out.println(customer + "번째 손님이 해물찜를 주문하셔서 현재 누적 금액 "
                    + total + "원 입니다.");
        } else if (select == 3) {
            total += 5000;
            System.out.println(customer + "번째 손님이 튀김요리를 주문하셔서 현재 누적 금액 "
                    + total + "원 입니다.");
        } else if (select == 4) {
            total += 12000;
            System.out.println(customer + "번째 손님이 자동차기름를 주문하셔서 현재 누적 금액 "
                    + total + "원 입니다.");
        } else if (select == 5) {
            System.out.println(customer + "번째 손님이 종료를 누르셔서 프로그램을 종료합니다.");
            System.out.println("오늘의 매출은 " + total + "원 입니다");

            break;
        } else {
            System.out.println("1번부터 5번까지만 선택해주세요.");

            continue;
        }
        customer++;

    }
}
}
