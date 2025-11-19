package model.data;

public enum Yaku {
    TSUMO("門前清自摸和", 1000),
    TANYAO("断么九", 1000);

    private final String name;
    private final int score;

    Yaku(String name, int score) {
        this.name = name;
        this.score = score;
    }

    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }
}
