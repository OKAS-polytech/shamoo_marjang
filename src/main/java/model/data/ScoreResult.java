package model.data;

import java.util.List;

public class ScoreResult {
    private final List<Yaku> yakuList;
    private final int score;

    public ScoreResult(List<Yaku> yakuList, int score) {
        this.yakuList = yakuList;
        this.score = score;
    }

    public List<Yaku> getYakuList() {
        return yakuList;
    }

    public int getScore() {
        return score;
    }
}
