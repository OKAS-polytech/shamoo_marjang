package model.data;

public enum TileType {
    MANZU("萬子"),
    PINZU("筒子"),
    SOUZU("索子"),
    JIHAI("字牌");

    private final String name;

    TileType(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
