import java.util.Scanner;

public class Test14 {
//    1. 1번 플레이어와 2번 플레이어가 숫자를 각각 총 2번씩 입력할 수 있게 한다.
//   2. 그 점수에 가장 빨리 맞출 수 있는 사람이 승리하게 하시오.
//
//
//
//
//
//
//            [문제출제 - 해당 문제에서 번째에 관한 문제는 없고, 번쨰는 모두 턴으로 인식해주시면 됩니다.]
//
//
//    지금부터 게임을 진행합니다
//
//
//    첫번째 번호 입력 : 680
//
//    두번째 번호 입력 : 80
//
//    세번째 번호 입력 : 340
//
//    네번째 번호 입력 : 20
//
//
//
//    번호 저장 완료.
//
//
//
//            자, 숫자는 제공되었고, 이제는 입력된 숫자가 모두 더해졌습니다.
//
//
//
//
//
//    우리는 그 답을 맞춰보도록 하겠습니다. 최대한 빠른 사람이 승리입니다.
//
//
//
//            1번 플레이어의 이름을 입력하여 주십시오.
//
//
//
//1번 플레이어 이름 입력 : 규민
//
//
//
//
//
//    이번엔 2번 플레이어의 이름을 입력하여 주십시오.
//
//
//
//2번 플레이어의 이름 : 승택
//
//
//
//
//
//    규민님,  승택님 반갑습니다.
//
//
//
//
//
//
//
//    지금부터 게임을 진행할 것인데, 몇 가지 소소한 규칙을 정하도록 하겠습니다.
//
//
//
//            규칙 1 :
//
//            5의 배수 번째 턴에 정답을 입력한 경우 오답으로 표출 되며, 정답이 + 1200이 된다.
//
//            7의 배수 번째 턴에 정답을 입력한 경우, 오답으로 표출 되며, 정답이 - 560이 된다.
//
//
//
//    규칙 2 :
//
//    만약 위 규칙 1번 때문에 아깝게 정답을 맞추지 못하는 사람의 턴[돌아오는 턴]에만, 아래 힌트가 제공된다.
//
//
//
//
//            힌트1. 힌트 1은 정답의 약수를 제공한다. 그러나 약수 중에서도 20이상의 숫자만 나타나야 하고,
//    약수의 개수가 최대 5개까지만 나올 수 있다. (약수가 5개 이하면 전부 나타난다.)
//
//    예시)   정답이 100인 경우
//
//    정답이 20의 배수입니다.
//
//    정답이 25의 배수입니다.
//
//    정답이 50의 배수입니다.
//
//    정답이 100의 배수입니다.
//
//    더 이상 일치하는 배수가 없습니다.
//
//            예시2) 정답이 50인 경우
//
//    정답이 25의 배수입니다.
//
//    정답이 50의 배수입니다.
//
//    더 이상 일치하는 배수가 없습니다.
//
//            힌트2. 최근 5턴 동안[서로 한 번씩 숫자를 입력하였을 경우가 한 턴]입력한 숫자 중에서,
//
//    정답이 존재하는 경우, "이전 최근 5턴 중에서 정답이 존재합니다"
//
//    정답이 존재하지 않는 경우, "이전 최근 5턴 중에서 정답이 존재하지 않습니다."
//
//    힌트3. 만약 위 힌트를 받고도, 정답을 못 풀었을 경우,
//
//    다음 사람이 바로 정답을 맞추는 것을 방지하기 위해 아래 같은 조건이 나타난다.
//
//    힌트1에서 나타난 값이 1개라면, 정답이 100이 +되고,
//
//    힌트1에서 나타난 값이 3개라면, 정답이 360이 +되고,
//
//    힌트1에서 나타난 값이 5개가 나타났다면, 정답이 1700이 +된다.
//
//            단, "더 이상 일치하는 배수가 없습니다"라는 문구는 포함되지 않는다.
//
//    힌트4. 힌트를 이미 받았는데, 정답을 못 맞추었다면, 패널티가 작동된다.
//
//    패널티란, 이후로 ?턴동안, 힌트를 받을 수 없게 되는 패널티이다.
//
//    힌트 1번에서 알려준 배수가 3개 미만이라면 해당 턴은 + 1이 된다.
//
//    힌트 2번에서 5턴 중에 정답이 존재하였는데도 맞추지 못했다면 턴은 + 3이된다.
//
//            힌트 3번에서 나온 값을 포함하여, 정답이 2000이상이라면, + 7턴이 된다.
//
//    힌트 3번에서 나온 값이 2000 미만이라면 -9턴이 된다.
//
//    기본 제공되는 패널티는 3턴이다.
//
//
//            규칙 3 : 8의 배수 번째 이후에도 정답이 나오지 않을 시 정답의 각 자리수 합을 힌트로 제공한다.
//
//    예시) 정답이 2500일 경우 7을 제공.
//
//
//
//    규칙 4 : 10턴의 배수 턴까지 정답이 나오지 않을 경우 정답의 자리수를 힌트로 제공한다.
//
//            예시) 정답이 450일 경우 3자리 수로 힌트가 제공된다.
//
//
//            ===========================컴퓨터가 알려주는 지원=========================
//            1.플레이어가 제시한 숫자보다 크거나 작을 시 컴퓨터가 알려줍니다.그럼 게임을 시작하겠습니다.
//    규민님부터 시작합니다.
//    규민님이 입력할 번호 : 1200
//    규민님이 입력하신 숫자가 답보다 더 작습니다.
//    승택님이 입력할 번호 : 480
//    정답이 승택님이 입력하신 숫자보다 큽니다.
//    규민님이 입력할 번호 : 1100
//    정답이 규민님이 입력하신 숫자보다 큽니다.
//    승택님이 입력할 번호 : 700
//    정답이 승택님이 입력하신 숫자보다 큽니다.
//    규민님이 입력할 번호 : 1120
//    정답입니다!! 완벽하십니다!! 멋지세요!!
//    규민님 승리!!
    static Scanner sc = new Scanner(System.in);
    static int answer;
    static int turn = 1;
    // 최근 5턴 기록
    static int[] player1History = new int[5];
    static int[] player2History = new int[5];

    static int historyIndex = 0;
    static int historySize = 0;

    // 다음 자기 턴에 힌트를 받을지
    static boolean player1Hint = false;
    static boolean player2Hint = false;

    // 힌트 금지 턴
    static int player1Penalty = 0;
    static int player2Penalty = 0;

    // 게임 종료 여부
    static boolean gameOver = false;
    public static void main(String[] args) {


        System.out.println("지금부터 게임을 진행합니다.");
        System.out.println();

        answer = inputNumbers();

        System.out.println();
        System.out.println("번호 저장 완료.");
        System.out.println();
        System.out.println("입력된 숫자가 모두 더해졌습니다.");
        System.out.println("최대한 빠르게 정답을 맞춰주세요.");

        sc.nextLine();


        System.out.println();

        System.out.print("1번 플레이어 이름 입력 : ");
        String player1 = sc.nextLine();

        System.out.print("2번 플레이어 이름 입력 : ");
        String player2 = sc.nextLine();

        System.out.println();
        System.out.println(
                player1 + "님, "
                        + player2 + "님 반갑습니다."
        );

        System.out.println(player1 + "님부터 시작합니다.");


        while (gameOver == false) {

            System.out.println();
            System.out.println(
                    "========== " + turn + "턴 =========="
            );



            int player1Num = playPlayer(player1, 1);

            if (gameOver == true) {
                break;
            }



            int player2Num = playPlayer(player2, 2);

            if (gameOver == true) {
                break;
            }



            player1History[historyIndex] = player1Num;
            player2History[historyIndex] = player2Num;

            historyIndex++;

            if (historySize < 5) {
                historySize++;
            }

            if (historyIndex == 5) {
                historyIndex = 0;
            }



            if (turn % 8 == 0) {
                digitSumHint();
            }



            if (turn % 10 == 0) {
                digitCountHint();
            }

            turn++;
        }


        System.out.println();
        System.out.println("============================");
        System.out.println("게임이 종료되었습니다.");
        System.out.println("============================");

        sc.close();
    }



    public static int inputNumbers() {

        int total = 0;

        for (int i = 1; i <= 4; i++) {

            System.out.print(
                    i + "번째 번호 입력 : "
            );

            total = total + sc.nextInt();
        }

        return total;
    }



    public static int playPlayer(String player, int playerNumber) {

        System.out.println();
        System.out.println("[" + player + "님의 차례]");

        boolean needHint;

        int penalty;


        if (playerNumber == 1) {

            needHint = player1Hint;
            penalty = player1Penalty;

        } else {

            needHint = player2Hint;
            penalty = player2Penalty;

        }


        boolean hintBlocked = false;

        if (penalty > 0) {

            hintBlocked = true;

            System.out.println("힌트 패널티가 적용 중입니다.");

            System.out.println("남은 패널티 : " + penalty + "턴");

            penalty--;


            if (playerNumber == 1) {

                player1Penalty = penalty;

            } else {

                player2Penalty = penalty;
            }
        }


        boolean gotHint = false;

        int hintCount = 0;

        boolean recentAnswerFound = false;


        if (needHint == true) {

            if (playerNumber == 1) {

                player1Hint = false;

            } else {

                player2Hint = false;
            }


            if (hintBlocked == true) {

                System.out.println();
                System.out.println("힌트를 받을 차례지만");

                System.out.println("패널티 때문에 이번 턴에는");

                System.out.println("힌트를 받을 수 없습니다.");

            } else {
                gotHint = true;

                hintCount = divisorHint();

                recentAnswerFound = recentFiveHint();
            }
        }


        System.out.println();

        System.out.print(player + "님이 입력할 번호 : ");

        int playerNum = sc.nextInt();


        if (playerNum == answer) {

            boolean special = false;

            if (turn % 5 == 0) {
                answer = answer + 1200;
                special = true;
            }

            if (turn % 7 == 0) {

                answer = answer - 560;

                special = true;
            }


            if (special == true) {
                if (playerNumber == 1) {

                    player1Hint = true;
                } else {

                    player2Hint = true;
                }

            } else {
                System.out.println("정답입니다!!");
                System.out.println("완벽하십니다!! 멋지세요!!");

                System.out.println(
                        player + "님 승리!!"
                );

                gameOver = true;

                return playerNum;
            }

        } else {
                if (playerNum < answer) {
                    System.out.println( player + "님이 입력하신 숫자가 " + "답보다 더 작습니다.");
                } else {
                System.out.println( player + "님이 입력하신 숫자가 " + "답보다 더 큽니다.");
                }
            }


        if (gotHint == true && playerNum != answer) {

            System.out.println();
            System.out.println("===== 힌트 3 =====");



            if (hintCount == 1) {

                answer = answer + 100;

                System.out.println("힌트1이 1개이므로 정답 +100");

            } else if (hintCount == 3) {

                answer = answer + 360;

                System.out.println("힌트1이 3개이므로 정답 +360");

            } else if (hintCount == 5) {

                answer = answer + 1700;

                System.out.println("힌트1이 5개이므로 정답 +1700");

            } else {

                System.out.println("힌트3에 의한 정답 변경이 없습니다.");
            }


            int newPenalty = 3;


            // 힌트1 결과 3개 미만
            if (hintCount < 3) {

                newPenalty = newPenalty + 1;
            }


            // 최근 5턴 중 정답 존재
            if (recentAnswerFound == true) {

                newPenalty = newPenalty + 3;
            }


            // 힌트3 적용 후 정답
            if (answer >= 2000) {

                newPenalty = newPenalty + 7;

            } else {

                newPenalty = newPenalty - 9;
            }


            // 음수 방지
            if (newPenalty < 0) {

                newPenalty = 0;
            }


            // 플레이어에게 패널티 저장
            if (playerNumber == 1) {

                player1Penalty = newPenalty;

            } else {

                player2Penalty = newPenalty;
            }


            System.out.println();
            System.out.println("===== 힌트 4 =====");

            System.out.println(
                    player
                            + "님은 앞으로 "
                            + newPenalty
                            + "턴 동안 힌트를 받을 수 없습니다."
            );
        }


        return playerNum;
    }


    // =====================================================
    // 규칙 2 - 힌트 1
    // 20 이상의 약수를 최대 5개
    // =====================================================

    public static int divisorHint() {

        System.out.println();
        System.out.println("===== 힌트 1 =====");

        int hintCount = 0;

        int tempAnswer = Math.abs(answer);


        for (int i = 20; i <= tempAnswer; i++) {

            if (tempAnswer % i == 0) {

                System.out.println(
                        "정답이 "
                                + i
                                + "의 배수입니다."
                );

                hintCount++;


                if (hintCount == 5) {
                    break;
                }
            }
        }


        System.out.println(
                "더 이상 일치하는 배수가 없습니다."
        );


        return hintCount;
    }


    // =====================================================
    // 규칙 2 - 힌트 2
    // 최근 5턴에서 현재 정답 찾기
    // =====================================================

    public static boolean recentFiveHint() {

        System.out.println();
        System.out.println("===== 힌트 2 =====");

        boolean found = false;


        for (int i = 0; i < historySize; i++) {

            if (player1History[i] == answer
                    || player2History[i] == answer) {

                found = true;

                break;
            }
        }


        if (found == true) {

            System.out.println(
                    "이전 최근 5턴 중에서 정답이 존재합니다."
            );

        } else {

            System.out.println(
                    "이전 최근 5턴 중에서 정답이 존재하지 않습니다."
            );
        }


        return found;
    }


    // =====================================================
    // 규칙 3
    // 8의 배수 턴
    // 정답 자리 숫자 합
    // =====================================================

    public static void digitSumHint() {

        int temp = Math.abs(answer);

        int sum = 0;


        while (temp > 0) {

            sum = sum + (temp % 10);

            temp = temp / 10;
        }


        System.out.println();
        System.out.println("============================");
        System.out.println("규칙 3 힌트");

        System.out.println(
                "현재 정답의 각 자리 숫자의 합은 "
                        + sum
                        + "입니다."
        );

        System.out.println("============================");
    }


    // =====================================================
    // 규칙 4
    // 10의 배수 턴
    // 정답 자리수
    // =====================================================

    public static void digitCountHint() {

        int temp = Math.abs(answer);

        int digit = 0;


        if (temp == 0) {

            digit = 1;

        } else {

            while (temp > 0) {

                digit++;

                temp = temp / 10;
            }
        }


        System.out.println();
        System.out.println("============================");
        System.out.println("규칙 4 힌트");

        System.out.println(
                "현재 정답은 "
                        + digit
                        + "자리 수입니다."
        );

        System.out.println("============================");
    }
}
