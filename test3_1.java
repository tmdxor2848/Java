import java.util.Scanner;

public class test3_1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int foodNum = selectFood(sc);

        String food = getFoodName(foodNum);

        int price = selectPrice(sc, foodNum);

        System.out.println(food + " " + price + "원을 선택하셨습니다.");

        System.out.println("몇 개를 주문 하시겠습니까?");
        int count = sc.nextInt();

        while (count <= 0) {
            System.out.println("주문 수량은 1개 이상이어야 합니다.");
            System.out.println("다시 주문 수량을 입력해주세요.");
            count = sc.nextInt();
        }

        printResult(food, price, count);


    }
    public static int selectFood(Scanner sc) {
        System.out.println("1. 감자 / 2. 옥수수 / 3. 수박");
        int foodNum = sc.nextInt();

        while (foodNum < 1 || foodNum > 3) {
            System.out.println("잘못 입력 하셨습니다.\n1번부터 3번 중에 선택해주세요.");
            foodNum = sc.nextInt();
        }
        return  foodNum;
    }

    public static String getFoodName(int foodNum) {
        if (foodNum == 1) {
            return "감자";
        }else if (foodNum == 2) {
            return "옥수수";
        }else {
            return "수박";
        }
    }

    public static int selectPrice(Scanner sc, int foodNum) {
        int priceNum;
        int price = 0;

        System.out.println("------------------------------------");

        if (foodNum == 1) {
            System.out.println("1번 감자를 선택했습니다.");
            System.out.println("1. 1000원 / 2. 2000원 / 3. 3000원");

            priceNum = sc.nextInt();

            while (priceNum < 1 || priceNum > 3) {
                System.out.println("잘못 입력했습니다. 1번부터 3번 중에서 선택해주세요.\n1. 1000원 / 2. 2000원 / 3. 3000원");
                priceNum = sc.nextInt();
            }

            if (priceNum == 1) {
                price = 1000;
            }else if (priceNum == 2){
                price = 2000;
            }else{
                price = 3000;
            }
        }else if (foodNum == 2){
            System.out.println("2번 옥수수를 선택했습니다.");
            System.out.println("1. 4000원 / 2. 5000원 / 3. 6000원");

            priceNum = sc.nextInt();
            while (priceNum < 1 || priceNum > 3) {
                System.out.println("잘못 입력했습니다. 1번부터 3번 중에서 선택해주세요.\n1. 4000원 / 2. 5000원 / 3. 6000원");
                priceNum = sc.nextInt();
            }

            if (priceNum == 1) {
                price = 4000;
            }else if (priceNum == 2){
                price = 5000;
            }else{
                price = 6000;
            }
        }else {
            System.out.println("3번 수박을 선택하셨습니다.");
            System.out.println("1. 10000원 / 2. 20000원 / 3. 30000원");

            priceNum = sc.nextInt();
            while (priceNum < 1 || priceNum > 3) {
                System.out.println("잘못 입력했습니다. 1번부터 3번 중에서 선택해주세요.\n1. 10000원 / 2. 20000원 / 3. 30000원");
                priceNum = sc.nextInt();
            }

            if (priceNum == 1) {
                price = 10000;
            } else if (priceNum == 2) {
                price = 20000;
            } else {
                price = 30000;
            }
        }

        return price;
    }

    public static void printResult(String food, int price, int count) {

            int totalPrice = price * count;

            System.out.println("---------------------------------------");
            System.out.println("선택 상품 : " + food);
            System.out.println("상품 가격 : " + price + "원");
            System.out.println("주문 수량 : " + count + "개");
            System.out.println("총 금액 : " + totalPrice + "원");

    }
}
