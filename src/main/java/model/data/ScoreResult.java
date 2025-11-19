package model.data;

import java.util.List;

public class ScoreResult {
    private final List<String> yakuList;
    private final int score;

    public ScoreResult(List<String> yakuList, int score) {
        this.yakuList = yakuList;
        this.score = score;
    }

    public List<String> getYakuList() {
        return yakuList;
    }

    public int getScore() {
        return score;
    }
}
