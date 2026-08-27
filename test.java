import java.util.Scanner;

public class test {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);



        System.out.print("첫 번째 사람 이름 : ");
        String name1 = scanner.next();

        System.out.print("두 번째 사람 이름 : ");
        String name2 = scanner.next();

        System.out.println(name1 + "의 첫 번째 음식 이름 : ");
        String food1Name = scanner.next();

        System.out.println(food1Name + "의 가격 : ");
        int food1price = scanner.nextInt();

        System.out.println(name1 + "의 두 번째 음식 이름 : ");
        String food2Name = scanner.next();

        System.out.println(food1Name + "의 가격 : ");
        int food2price = scanner.nextInt();

        System.out.println(name1 + "의 세 번째 음식 이름 : ");
        String food3Name = scanner.next();

        System.out.println(food3Name + "의 가격 : ");
        int food3price = scanner.nextInt();

        System.out.println(name2 + "의 첫 번째 음식 이름 : ");
        String food4Name = scanner.next();

        System.out.println(food4Name + "의 가격 : ");
        int food4price = scanner.nextInt();

        System.out.println(name1 + "의 두 번째 음식 이름 : ");
        String food5Name = scanner.next();

        System.out.println(food5Name + "의 가격 : ");
        int food5price = scanner.nextInt();

        System.out.println(name1 + "의 세 번째 음식 이름 : ");
        String food6Name = scanner.next();

        System.out.println(food6Name + "의 가격 : ");
        int food6price = scanner.nextInt();

        int pay = food1price + food2price + food3price + food4price + food5price + food6price;
        int pay1 = food1price + food2price + food3price;
        int pay2 = food4price + food5price + food6price;
        int pay3 = pay2 - pay1;

        System.out.println("총 합은 "+ pay + "원이 나왔습니다.");
        System.out.println(name1 + "는 " + pay1 + "원 지불하고");
        System.out.println(name2 + "는 " + pay2 + "원 지불하였습니다.");
        System.out.println(name2 + "는 " + name1 + "보다"+ pay3 + "원 더 지불하였습니다.");
    }
}
