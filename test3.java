import java.util.Scanner;

public class test3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String food = "";
        int price = 0;

        System.out.println("1. 감자 / 2. 옥수수 / 3. 수박");
        int num = sc.nextInt();

        if (num == 1) {
            food = "감자";
            System.out.println("1번 감자를 선택 하셨습니다.");
            System.out.println("---------------------------");
            System.out.println("1. 1000원 / 2.2000원 / 3.3000원");
            int num1 = sc.nextInt();
            if (num1 == 1) {
                price = 1000;
            } else if (num1 == 2) {
                price = 2000;
            } else if (num1 == 3) {
                price = 3000;
            }
        } else if (num == 2) {
            food = "옥수수";
            System.out.println("2번 옥수수를 선택 하셨습니다.");
            System.out.println("---------------------------");
            System.out.println("1. 4000원 / 2.5000원 / 3.6000원");
            int num1 = sc.nextInt();
            if (num1 == 1) {
                price = 4000;
            } else if (num1 == 2) {
                price = 5000;
            } else if (num1 == 3) {
                price = 6000;
            }
        } else if (num == 3) {
            food = "수박";
            System.out.println("3번 수박을 선택 하셨습니다.");
            System.out.println("---------------------------------------");
            System.out.println("1. 10000원 / 2.20000원 / 3.30000원");
            int num1 = sc.nextInt();
            if (num1 == 1) {
                price = 10000;
            } else if (num1 == 2) {
                price = 20000;
            } else if (num1 == 3) {
                price = 30000;
            }
        }

        System.out.println(food + " " + price + "을 선택 하셨습니다.");
        System.out.println("몇 개를 주문하시겠습니까?");
        int count = sc.nextInt();

        if (count > 0) {
            int price1 = price * count;
            System.out.println("---------------------------------------");
            System.out.println("선택 상품 : " + food);
            System.out.println("상품 가격 : " + price);
            System.out.println("주문 수량 : " + count);
            System.out.println("총 금액 : " + price1);

        }
    }
}
