package model.data;

public class Tile {
    private final String type;
    private final int number;

    public Tile(String type, int number) {
        this.type = type;
        this.number = number;
    }

    public String getType() {
        return type;
    }

    public int getNumber() {
        return number;
    }

    @Override
    public String toString() {
        if (type.equals("字牌")) {
            String[] honors = {"", "東", "南", "西", "北", "白", "發", "中"};
            return honors[number];
        } else {
            String[] numbers = {"", "一", "二", "三", "四", "五", "六", "七", "八", "九"};
            return numbers[number] + type.substring(0, 1);
        }
    }
}
