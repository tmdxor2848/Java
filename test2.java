import java.util.Scanner;

public class test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("a : ");
        int a = sc.nextInt();
        System.out.print("b : ");
        int b = sc.nextInt();
        System.out.print("c : ");
        int c = sc.nextInt();
        System.out.print("d : ");
        int d = sc.nextInt();
        System.out.print("e : ");
        int e = sc.nextInt();
        System.out.print("f : ");
        int f = sc.nextInt();
        System.out.print("g : ");
        int g = sc.nextInt();

        boolean A;
        A = a >= 5000 && a <= 10000;

        boolean B;
        B = b >= 4000;

        boolean C;
        if (b > a) {
            C = c == a + b;
        } else if (b < a) {
            C = c == a + b - 300;
        } else {
            C = false;
        }

        boolean D;
        D = d == a + b + c;

        boolean E;
        E = e < (a + b + c) * 3;

        boolean F;
        F = f == a+b+c+d+e+5000;

        boolean G;
        G = g == f*2;



        if (!A && !B && !C && !D && !E && !F && !G){
            System.out.println("모두 잘못 되었습니다.");
        } else {
            if (!A) {
                System.out.print("a ");
            }
            if (!B) {
                System.out.print("b ");
            }
            if (!C) {
                System.out.print("c ");
            }
            if (!D) {
                System.out.print("d ");
            }
            if (!E) {
                System.out.print("e ");
            }
            if (!F) {
                System.out.print("f ");
            }
            if (!G) {
                System.out.print("g");
            }
            System.out.print("가 잘못 되었습니다.");
        }
    }
}
