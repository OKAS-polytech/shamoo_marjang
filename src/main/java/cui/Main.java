package cui;

import model.data.Hand;
import model.data.ScoreResult;
import model.data.Tile;
import model.logic.GameController;
import model.logic.WinLogic;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        GameController gameController = new GameController();
        WinLogic winLogic = new WinLogic();
        Scanner scanner = new Scanner(System.in);

        gameController.startGame();
        int turn = 0;

        while (true) {
            turn++;
            System.out.println("========================================");
            System.out.println("ツモ回数: " + turn);

            Hand hand = gameController.getHand();
            hand.sort();

            System.out.println("手牌: " + hand.getTiles().stream().map(Tile::toString).collect(Collectors.joining(" ")));

            gameController.drawTile();
            Tile drawnTile = hand.getTiles().get(hand.getTiles().size() - 1); // Drawn tile is the last one before sorting
            System.out.println("ツモ: " + drawnTile);
            hand.sort(); // sort after showing the drawn tile

            // Create a temporary hand for win check
            Hand tempHand = new Hand(new ArrayList<>(hand.getTiles()));
            if (winLogic.isWin(tempHand)) {
                System.out.println("========================================");
                System.out.println("おめでとうございます！ツモ和了です！");
                ScoreResult result = winLogic.calculateScore(tempHand);
                System.out.println("役: " + result.getYakuList().stream().map(yaku -> yaku.getName()).collect(Collectors.joining(", ")));
                System.out.println("点数: " + result.getScore() + "点");
                break;
            }

            System.out.print("捨て牌を選択してください (1-14): ");
            int discardIndex = -1;
            while(discardIndex < 1 || discardIndex > 14) {
                try {
                    discardIndex = Integer.parseInt(scanner.nextLine());
                     if(discardIndex < 1 || discardIndex > 14) {
                        System.out.println("1から14の数字を入力してください。");
                     }
                } catch (NumberFormatException e) {
                    System.out.println("無効な入力です。数字を入力してください。");
                }
            }

            gameController.discardTile(discardIndex - 1);

            // This part is for checking win by Ron, which is not in the scope of this project.
            // However, to prevent bugs, we ensure that a win check after discard is evaluated correctly.
            // Since there is no opponent, this part of the code will never be reached in a winning state.
            Hand afterDiscardHand = new Hand(new ArrayList<>(gameController.getHand().getTiles()));
            if (winLogic.isWin(afterDiscardHand)) {
                 // This block should not be reached
                 System.out.println("Error: Win detected after discard unexpectedly.");
                 break;
            }
        }

        scanner.close();
    }
}
