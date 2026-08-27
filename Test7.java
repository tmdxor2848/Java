import java.util.Scanner;

public class Test7 {
//    본인이 생각하는 숫자 ?가지를 더하는 프로그램을 개발해보자.
//
//   몇 가지 수를 입력받을 지 알아보자.
//   아래 예시의 경우에는, 4개를 입력받은 경우의 수이다.
//
//   몇 개의 숫자를 입력받으시겠습니까? : 4
//
//   처음에 입력받을 숫자 : 1
//   두 번째 숫자 : 2
//      1[본인이 생각한 숫자] + 2[본인이 생각한 숫자] = 3
//      두 번째 숫자 : 5
//      3[결과값] + 5[본인이 생각한 숫자] = 8[결과값]
//      두 번째 숫자 : 6
//      8[결과값] + 6[본인이 생각한 숫자] = 14[결과값]
    static Scanner sc = new Scanner(System.in);
public static void main(String[] args) {


    System.out.print("몇 개의 숫자를 입력받으시겠습니까? : ");
    int count = sc.nextInt();

        System.out.print("1번째 숫자를 입력해 주세요 : ");
        int total = sc.nextInt();
    if (count==1) {
        System.out.println(total + "[본인이 생각한 숫자] = " + total + "[결과값]");
        return;
    }

    for (int i = 2; i <= count; i++) {
        System.out.print(i + "번째 숫자를 입력해 주세요 : ");
        int num = sc.nextInt();

        if (i == 2){
        System.out.println(total + "[본인이 생각한 숫자] + " + num +
                            "[본인이 생각한 숫자] = " + (total + num) + "[결과값]");
        total += num;
        } else {
            System.out.println(total + "[결과값] + " + num +
                    "[본인이 생각한 숫자] = " + (total + num) + "[결과값]");
        }
    total += num;
    }
}
}
