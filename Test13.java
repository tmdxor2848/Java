import java.util.Scanner;

public class Test13 {
//    그곳에서 안내판이 보인다. [1.껌5000원 2.과자7000원 3.복숭아4000 4.환불 5.종료]
//
//            [문제출제 - 누가 보더라도 이해하기 쉬운 인터페이스를 구현해주세요.]
//            [문제출제 - 누가 무엇을 주문하든지, 몇 번째 사람인지, 누적금액이 얼마인지, 해당 음식을 몇 번째 사먹는 것인지 늘 나타내세요.
//            [문제출제 - 환불에서는 전체 환불과, 개별 환불 메뉴로 나누어주세요.]
//            [문제출제 - 껌은 5개를 초과로 구매할 수 없습니다.]
//            [문제출제 - 5번 종료를 눌렀을 때, 만약 과자가 10의 배수가 아니라면 다시 구매할 수 있게 만들어주세요. 단, 현재 과자가 몇 개고, 몇 개를 더 주문해야 하는지 나타내세요.]
//            [문제출제 - 5번 종료를 눌렀을 때, 3번 복숭아가 과자보다 적다면 다시 구매할 수 있게 만드세요. 단, 현재 과자가 몇 개고, 복숭아가 몇 개니 복숭아 몇 개를 더 주문해야 하는지 나타내세요.]
//            [문제출제 - 5번 종료가 정상적으로 실행되었다면 아래가 나타납니다.]
//
//            ===매출표===
//
//    오늘의 매출 : 5000원
//    껌 x 1개 : 5000원
//
//   [문제출제 - 위처럼, 아예 구매하지 않은 제품에 한해서는 매출표에 나타내지 않습니다.]

    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        int totalPrice = 0;
        int gumPrice = 5000;
        int snackPrice = 7000;
        int peachPrice = 4000;

        int gumCount = 0;
        int gumBuyCount = 0;
        int snackCount = 0;
        int snackBuyCount = 0;
        int peachCount = 0;
        int peachBuyCount = 0;
        int manCount = 0;

        while (true) {
            System.out.println("====================");
            System.out.println("1. 껌    5000원");
            System.out.println("2. 과자   7000원");
            System.out.println("3. 복숭아    4000원");
            System.out.println("4. 환불");
            System.out.println("5. 종료");
            System.out.println("====================");

            System.out.print("번호를 선택하세요.");

            int num = sc.nextInt();

            if (num == 1) {
                if (gumCount == 5) {
                    System.out.println("====================");
                    System.out.println("껌은 매진되어 더 이상 구매하실 수 없습니다..");

                } else {
                    while (true) {

                        System.out.println("====================");
                        System.out.print("껌을 몇 개 구매하시겠습니까?(최대 5개)");

                        int count = sc.nextInt();

                        if (gumCount + count > 5) {
                            System.out.println("====================");
                            System.out.println("껌은 최대 5개만 구매 가능합니다");
                            System.out.println("현재 껌 구매 갯수는 " + gumCount + "개 입니다.");
                            System.out.println("추가 구매 가능한 껌의 갯수는 " + (5 - gumCount) + "개 입니다.");
                            break;
                        } else {
                            gumCount = gumCount + count;
                            totalPrice = totalPrice + (5000 * gumCount);
                            manCount++;
                            gumBuyCount++;


                            System.out.println("====================");
                            System.out.println(gumBuyCount + "번째 껌 주문건 입니다.");
                            System.out.println(manCount + "번째 손님이");
                            System.out.println("껌 " + count + "개를 구매해 총 " + (5000 * count) + "원이 추가 되었습니다.");
                            System.out.println("현재 누적 금액은 " + totalPrice + "원 입니다.");
                            break;
                        }
                    }
                }
            } else if (num == 2) {
                System.out.println("====================");
                System.out.print("과자를 몇 개 구매 하시겠습니까?");
                int count = sc.nextInt();

                snackCount = snackCount + count;
                totalPrice = totalPrice + (7000 * count);

                manCount++;
                snackBuyCount++;

                System.out.println("====================");
                System.out.println(snackBuyCount + "번째 과자 주문건 입니다.");
                System.out.println(manCount + "번째 손님이");
                System.out.println("과자 " + count + "개를 구매해 총 " + (7000 * count) + "원이 추가 되었습니다.");
                System.out.println("현재 누적 금액은 " + totalPrice + "원 입니다.");
            } else if (num == 3) {
                System.out.println("====================");
                System.out.print("복숭아 몇 개를 주문하시겠습니까?");
                int count = sc.nextInt();

                peachBuyCount++;
                manCount++;

                peachCount = peachCount + count;
                totalPrice = totalPrice + (4000*count);

                System.out.println("====================");
                System.out.println(peachBuyCount + "번째 과자 주문건 입니다.");
                System.out.println(manCount + "번째 손님이");
                System.out.println("복숭아 " + count + "개를 구매해 총 " + (4000 * count) + "원이 추가 되었습니다.");
                System.out.println("현재 누적 금액은 " + totalPrice + "원 입니다.");
            } else if (num == 4) {
                while (true) {
                    System.out.println("====================");
                    System.out.println("1. 전체 환불");
                    System.out.println("2. 개별 환불");
                    System.out.println("3. 취소");

                    int count = sc.nextInt();

                    if (count == 1) {
                        if (totalPrice == 0) {
                            System.out.println("환불할 상품이 없습니다.");
                            continue;
                        }
                        gumCount = 0;
                        snackCount = 0;
                        peachCount = 0;
                        totalPrice = 0;
                        System.out.println(totalPrice + "원이 환불 되었습니다.");
                        break;
                    } else if (count == 2) {
                        System.out.println("====================");
                        System.out.println("개별 환불");
                        System.out.println("1. 껌 : " + gumCount + "개");
                        System.out.println("2. 과자 : " + snackCount + "개");
                        System.out.println("3. 복숭아 : " + peachCount + "개");
                        System.out.println("4. 취소");
                        System.out.print("번호를 입력하세요 : ");
                        int count1 = sc.nextInt();

                        if (count1 == 1) {
                            if (gumCount == 0) {
                                System.out.println("====================");
                                System.out.println("환불할 껌이 없습니다.");
                                continue;
                            }
                            System.out.println("====================");
                            System.out.println("환불할 껌 갯수 : ");
                            int countGum = sc.nextInt();
                            if (countGum > gumCount) {
                                System.out.println("구매갯수를 초과하여 환불 할 수 없습니다.");
                                System.out.println("현재 총 껌 갯수는 " + gumCount + "개 입니다.");
                                continue;
                            }
                            gumCount = gumCount - countGum;
                            totalPrice = totalPrice - (5000* countGum);

                            System.out.println("====================");
                            System.out.println("껌 " + countGum + "개를 환불하여, ");
                            System.out.println("총 " + (5000* countGum) + "원이 환불 되었습니다.");
                            System.out.println("남은 껌 : " + gumCount + "개");
                            System.out.println("현재 총 금액 : " + totalPrice + "원");

                        } else if (count1 == 2) {
                            if (snackCount == 0) {
                                System.out.println("====================");
                                System.out.println("환불할 과자가 없습니다.");
                                continue;
                            }
                            System.out.println("====================");
                            System.out.println("환불할 과자 갯수 : ");
                            int countSnack = sc.nextInt();
                            if (countSnack > snackCount) {
                                System.out.println("====================");
                                System.out.println("구매갯수를 초과하여 환불 할 수 없습니다.");
                                System.out.println("현재 총 과자 갯수는 " + snackCount + "개 입니다.");
                                continue;
                            }
                            snackCount = snackCount - countSnack;
                            totalPrice = totalPrice - (7000* countSnack);
                            System.out.println("====================");
                            System.out.println("과자 " + countSnack + "개를 환불하여, ");
                            System.out.println("총 " + (7000 * countSnack) + "원이 환불 되었습니다.");
                            System.out.println("남은 껌 : " + snackCount + "개");
                            System.out.println("현재 총 금액 : " + totalPrice + "원");
                        } else if (count1 == 3) {
                            if (peachCount == 0) {
                                System.out.println("====================");
                                System.out.println("환불할 복숭아가 없습니다.");
                                continue;
                            }
                            System.out.println("====================");
                            System.out.println("환불할 복숭아 갯수 : ");
                            int countPeach = sc.nextInt();
                            if (countPeach > peachCount) {
                                System.out.println("====================");
                                System.out.println("구매갯수를 초과하여 환불 할 수 없습니다.");
                                System.out.println("현재 총 복숭아 갯수는 " + peachCount + "개 입니다.");
                                continue;
                            }
                            peachCount = peachCount - countPeach;
                            totalPrice = totalPrice - ( 4000* countPeach);
                            System.out.println("====================");
                            System.out.println("복숭아 " + countPeach + "개를 환불하여, ");
                            System.out.println("총 " + (7000 * countPeach) + "원이 환불 되었습니다.");
                            System.out.println("남은 껌 : " + peachCount + "개");
                            System.out.println("현재 총 금액 : " + totalPrice + "원");
                        } else if (count1 == 4) {
                            break;
                        } else {
                            System.out.println("====================");
                            System.out.println("잘못 입력 하셨습니다.");
                        }
                    } else if (count == 3) {
                        break;
                    }
                }
            } else if (num == 5) {
                if (snackCount % 10 != 0) {
                    int needSnack = 10 - (snackCount % 10);
                    System.out.println("====================");
                    System.out.println("과자가 10의 배수만큼 구매하셔야 합니다.");
                    System.out.println("현재 총 " + snackCount + "개 입니다");
                    System.out.println(needSnack + "개 더 구매하셔야 합니다.");
                } else if (peachCount < snackCount) {
                    int needPeach = snackCount - peachCount;
                    System.out.println("====================");
                    System.out.println("복숭아가 과자보다 많아야 합니다.");
                    System.out.println("현재 복숭아 개수 : " + peachCount + "개");
                    System.out.println("현재 과자 개수 : " + snackCount + "개");
                    System.out.println("복숭아를 " + needPeach + "개 이상 구매해주세요.");

                }else{
                    break;
                }

            } else {
                System.out.println("잘못 입력하셨습니다.");
            }

        }
        if (manCount == 0) {
            System.out.println("====================");
            System.out.println("아무도 방문하지 않았습니다.ㅜㅜ");
        }
        System.out.println("====================");
        System.out.println("총 : " + manCount + "명이 다녀갔습니다.");
        if (gumCount > 0) {
            System.out.println("====================");
            System.out.println("껌 : ");
            System.out.println(gumBuyCount + "번 구매 ");
            System.out.println(gumCount + "개 구매");
            System.out.println("총 : " + (5000 * gumCount)+"원");
        }
        if (snackCount > 0) {
            System.out.println("====================");
            System.out.println("과자 : ");
            System.out.println(snackBuyCount + "번 구매 ");
            System.out.println(snackCount + "개 구매");
            System.out.println("총 : " + (7000 * snackCount)+"원");
        }
        if (peachCount > 0) {
            System.out.println("====================");
            System.out.println("복숭아 : ");
            System.out.println(peachBuyCount + "번 구매 ");
            System.out.println(peachCount + "개 구매");
            System.out.println("총 : " + (4000 * peachCount)+"원");
        }
    }
}
