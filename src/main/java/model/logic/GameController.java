package model.logic;

import model.data.Hand;
import model.data.Tile;
import model.data.Wall;

import java.util.ArrayList;

public class GameController {

    private Wall wall;
    private Hand hand;

    public GameController() {
        this.wall = new Wall();
        this.hand = new Hand(new ArrayList<>());
    }

    public void startGame() {
        wall.shuffle();
        for (int i = 0; i < 13; i++) {
            hand.add(wall.draw());
        }
    }

    public void drawTile() {
        hand.add(wall.draw());
    }

    public void discardTile(int index) {
        hand.remove(index);
    }

    public Hand getHand() {
        return hand;
    }
}
