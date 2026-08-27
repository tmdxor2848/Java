import java.util.Scanner;

public class Test10 {
//    [문제출제 - 사람이 구매할 때마다, 몇 번째 손님이 구매하는 건지 나타내시오. 또한, 현재 누
//    적금액이 얼마인지도 늘 나타내세요.]
//            1.장 어덮밥(5000원) 2.옥수수콘(10000원) 3.감자튀김(3000원) 4.총 가격
//    선택할 번호 : 1
//            1번 장어덮밥을 선택하셨습니다.
//    선택할 번호 : 4
//    감사합니다. 총 가격은 5000원입니다.
//    계속 구매하시겠다면 1번, 아니면 2번을 눌러주세요.
//    선택할 번호 : 1
//    계속 진행합니다
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int total = 0;

    for (int i= 1; ; i++) {
        System.out.println("");
        System.out.println("1.장어덮밥(5000원)");
        System.out.println("2.옥수수콘(10000원)");
        System.out.println("3.감자튀김(3000원)");
        System.out.println("4.총 가격");
        System.out.print("메뉴를 선택 하세요 :");
        int select = sc.nextInt();

        if (select == 1) {
            total += 5000;
            System.out.println(i + "번째 고객님이 장어덥밥을 선택하셨습니다.");
            System.out.println("현재 누적 금액은 " + total + "원 입니다.");
        } else if (select == 2) {
            total += 10000;
            System.out.println(i + "번째 고객님이 옥수수콘을 선택하셨습니다.");
            System.out.println("현재 누적 금액은 " + total + "원 입니다.");
        } else if (select == 3) {
            total += 3000;
            System.out.println(i + "번째 고객님이 감자튀김을 선택하셨습니다.");
            System.out.println("현재 누적 금액은 " + total + "원 입니다.");
        } else if (select == 4) {
            i--;
            System.out.println("감사합니다. 총 가격은 " + total + "원입니다.");
            System.out.println("계속 구매하시겠다면 1번, 아니면 2번을 눌러주세요.");
            int num = sc.nextInt();
            if (num == 1) {
                System.out.println("계속 진행합니다.");
            }else if (num == 2) {
                System.out.println("총 " + i + "명의 손님이 다녀갔고,");
                System.out.println(total + "원의 누적 금액이 있습니다.");
                System.out.println("종료합니다.");
                break;
            }else {
                System.out.println("없는 번호입니다. 다시 입력해 주세요.");
            }
        } else {
            System.out.println("없는 번호입니다. 다시 입력해 주세요.");
        }
    }
}
}
