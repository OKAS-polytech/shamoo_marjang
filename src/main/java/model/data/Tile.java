package model.data;

public class Tile {
    private final TileType type;
    private final int number;

    public Tile(TileType type, int number) {
        this.type = type;
        this.number = number;
    }

    public TileType getType() {
        return type;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        if (type == TileType.JIHAI) {
            String[] honors = {"", "東", "南", "西", "北", "白", "發", "中"};
            return honors[number];
        } else {
            String[] numbers = {"", "一", "二", "三", "四", "五", "六", "七", "八", "九"};
            return numbers[number] + type.toString().substring(0, 1);
        }
    }
}
