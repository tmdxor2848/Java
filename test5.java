import java.util.Scanner;

public class test5 {
        /*
   [1.기본 문제출제 : 누가 보더라도 이해하기 쉽게 코드를 작성하시오.]
   [2.기본 문제출제 : 누가 보더라도 프로그램을 사용할 수 있게 제대로 정의해주시오]
   [3.기본 문제출제 : 아래 문제의 경우 음식이 세 가지로 분류되어 있는데, 본인이 두 가지를 더 추가해서 만든다.]
   [4.기본 문제출제 : 참고로 이 문제는 풀 수 있는 방식이 워낙 많고, 도움이 될 수 있는 문제기 때문에, 본인이 풀었을 경우, 다른 방식으로 또 풀어보겠다. 이후 피드백을 드림.]
        2번 기본 문제출제에 대한 예시
        떡볶이 금액 : 10000 같은 식으로, 숫자만 입력받는 형태가 아닌, 누가 보더라도 이해하고 프로그램을 사용할 수 있게.

        철수와 영희가 있다.
                둘이 가진 금액은 애초에 10000원으로,
                처음에 용돈을 추가적으로 입력받는다.
                추가적으로 입력받으면, 현재 금액이 얼마인지 바로 나타내준 후,
                바로 떡볶이 금액, 우동 금액, 과자 금액을 입력받는다.
        그리고
        바로 떡볶이를 몇 개를 주문하겠냐는 메시지가 나타난다.
                이곳에서 20개를 입력하게 되면 10000원밖에 없기 때문에 10000원이 부족해진다.

   =문단2=
                돈이 부족하지 않을 경우에는 떡볶이는 얼마였고, 현재 얼마가 남았다는 문장과 함께
        바로 떡볶이 > 우동 > 과자로 넘어가면 되지만,
        만약 위처럼 돈이 부족한 경우에는 현재 얼마가 부족한지 나타내고,
                추가적으로 용돈을 입력받을 수 있게 만든다.
                추가적으로 용돈을 받은 경우에는 얼마를 입력받아서 얼마가 되었다. 라는 형식으로 나타내면 되고,
        그곳에서 돈이 부족하지 않은 경우에는 떡볶이는 얼마였고, 현재 얼마가 남았다는 문장과 함께
        다음 떡볶이 > 우동 > 과자로 넘어가게 된다.

        위 문단2에서 이미 추가적으로 용돈을 받았기 때문에 더는 용돈을 추가적으로 받을 수 없다.
                이후 우동이나 과자에서 돈이 부족한 경우 주인장에게 쫓겨나게 만드시오.
        단, 이 문제의 경우에는 떡볶이에서 돈이 부족하지 않은 경우의 수도 존재한다.
                만약 떡볶이에서 돈이 부족하지 않았다면, 우동에서 부족했을 경우, 용돈을 받고 과자에서도 부족하다면 과자에서 쫓겨났을 것이고,
        만약 돈이 아예 부족하지 않을 만큼 많이 받은 경우에는 셋 다 사먹어도 무난하게 마지막 금액이 나타났을 수 있다.
        즉, 상황에 따라 변화하는 알고리즘을 작성하시오.
        */
    static Scanner sc = new Scanner(System.in);
    static int money = 10000;
    static boolean addMoneyCheck = false;
    public static void main(String[] args) {
        System.out.println("처음 가진 금액은 " + money + "원 입니다.");
        System.out.print("받을 용돈을 입력 하세요 : ");
        int addMoney = sc.nextInt();

        money += addMoney;

        System.out.println(addMoney + "원 을 받아 "+"현재 금액은 " + money + "원 입니다.");

        int tteokbokki = price("떡볶이");
        int udon = price("우동");
        int snack = price("과자");
        int ramen = price("라면");
        int eomuk  = price("어묵");

        if(!buyFood("떡볶이", tteokbokki)) {
            return;
        }
        if (!buyFood("우동", udon)) {
            return;
        }
        if (!buyFood("과자", snack)) {
            return;
        }
        if (!buyFood("라면", ramen)) {
            return;
        }
        if (!buyFood("어묵", eomuk)) {
            return;
        }

        System.out.println("모든 음식을 구매했습니다.");
        System.out.println("마지막 남은 금액은 " + money + "원입니다.");

    }
    public static int price(String food) {
        System.out.print(food + " 가격을 입력해 주세요 : ");
        int price1 = sc.nextInt();
        return price1;
    }

    public static boolean buyFood(String food, int price){
        System.out.println(food + "를 몇 개 주문하시겠습니까? : ");
        int count = sc.nextInt();

        int total = price * count;

        System.out.println(food + "의 " + count + "개 금액은 " + total + "원 입니다.");

        if (money >= total) {
            money -= total;
            System.out.println("구매 후 남은 금액은 "+ money+"원 입니다.");
        return true;
        }

        if(total > money) {
            int minusMoney = total - money;

            System.out.println(minusMoney + "원이 부족합니다.");
            if (!addMoneyCheck){
            System.out.print("추가로 받을 용돈을 입력 하세요. : ");
            int addMoney = sc.nextInt();

            addMoneyCheck = true;

            money += addMoney;

            if (money >= total) {
                money -= total;
                System.out.println(food + "의 총 금액은 " + total +"원 이였습니다.\n구매 후 남은 금액은 "+ money+"원 입니다.");
                return true;
            }else {
                minusMoney =  total - money;
                System.out.println(addMoney+ "원을 받아 " + money + "원이 되었지만 " + minusMoney + "원이 부족합니다.");
                System.out.println(food + "주인장에 의해 분식집에서 쫒겨났습니다.ㅜㅜ");
                return false;
            }
            }
                System.out.println("이미 용돈을 받았습니다."+ minusMoney + "원이 부족합니다.");
                System.out.println("주인장에 의해 분식집에서 쫒겨났습니다.ㅜㅜ");
                return false;

        }
        return false;
    }

}
