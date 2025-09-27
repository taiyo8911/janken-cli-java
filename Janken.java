import java.io.Console;

public class Janken {
    public static void main(String[] args) {
        // startGame()を呼び出し、遊ぶ回数をplayGame()に渡す
        int gameTimes = startGame();
        playGame(gameTimes);
    }

    // コンソールからの入力を返す
    private static String inputReader(String message) {
        // コンソールを使用するためのオブジェクトを取得
        Console console = System.console();
        // コンソールが利用できない場合は、エラーメッセージを表示して処理を終了
        if (console == null) {
            System.out.println("コンソールが利用できません。終了します。");
            return "";
        } else {
            return console.readLine(message);
        }
    }

    // inputReader()を呼び出して、数値で受け取る
    public static int startGame() {
        // コンソールの入力値を受け取る
        String inputText = inputReader("遊ぶ回数を入力してください: ");

        // 入力値が1以上の数値になるまでループ
        while (true) {
            // 入力値が数値でない場合は、エラーメッセージを表示して再度入力を促す
            try {
                int gameTimes = Integer.parseInt(inputText);
                if (gameTimes < 1) {
                    System.out.println("1以上の整数を入力してください。");
                    inputText = inputReader("遊ぶ回数を入力してください: ");
                } else {
                    return gameTimes;
                }
            } catch (NumberFormatException e) {
                System.out.println("数字を入力してください。");
                inputText = inputReader("遊ぶ回数を入力してください: ");
            }
        }
    }

    // じゃんけんの手を入力させるメソッド
    private static int inputPlayerHand() {
        while (true) {
            String inputText = inputReader("1:グー, 2:チョキ, 3:パー： ");
            try {
                int playerHand = Integer.parseInt(inputText);
                if (playerHand >= 1 && playerHand <= 3) {
                    return playerHand;
                } else {
                    System.out.println("1-3の数値を入力してください。");
                }
            } catch (NumberFormatException e) {
                System.out.println("整数を入力してください。");
            }
        }
    }

    // じゃんけんを開始する
    private static void playGame(int gameTimes) {
        System.out.println(gameTimes + "回ゲームを行います。");

        // 初期化
        int winCount = 0;
        int loseCount = 0;

        for (int i = 1; i <= gameTimes; i++) {
            System.out.println("--------------------");
            System.out.println(i + "回戦目です。");

            int playerHand = inputPlayerHand();
            int cpuHand = generateCpuHand();
            displayCpuHand(cpuHand);

            int result = handsJudge(playerHand, cpuHand);
            if (result == 1) {
                winCount++;
            } else if (result == 2) {
                loseCount++;
            }
        }

        displayResults(gameTimes, winCount, loseCount);
    }

    // CPUの手をランダムで返す。[1-3]
    private static int generateCpuHand() {
        return (int) (Math.random() * 3) + 1;
    }

    // CPUの手を表示する
    private static void displayCpuHand(int cpuHand) {
        String[] hands = { "グー", "チョキ", "パー" };
        System.out.println("CPU：" + hands[cpuHand - 1]);
    }

    // じゃんけんの結果を返す
    private static int handsJudge(int playerHand, int cpuHand) {
        if (playerHand == cpuHand) {
            System.out.println("引き分け");
            return 0;
        } else if ((playerHand == 1 && cpuHand == 2) ||
                (playerHand == 2 && cpuHand == 3) ||
                (playerHand == 3 && cpuHand == 1)) {
            System.out.println("勝ち");
            return 1;
        } else {
            System.out.println("負け");
            return 2;
        }
    }

    // 結果を表示する
    private static void displayResults(int gameTimes, int winCount, int loseCount) {
        System.out.println("--------------------");
        System.out.println("ゲーム終了");
        System.out.println("総ゲーム数：" + gameTimes);
        System.out.println("勝利数：" + winCount);
        System.out.println("敗北数：" + loseCount);
        System.out.println("引き分け数：" + (gameTimes - winCount - loseCount));
        System.out.println("勝率：" + calculateWinRate(winCount, gameTimes) + "%");
    }

    // 勝率を計算する
    private static double calculateWinRate(int winCount, int gameTimes) {
        return (double) winCount / gameTimes * 100;
    }
}
