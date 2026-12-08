
package otsumami;

public class Move {

    String name;
    String type;
    int power;
    boolean selfOnly;
    boolean special;

    // コンストラクタ
    public Move(String name, String type, int power,
                boolean selfOnly, boolean special) {

        this.name = name;
        this.type = type;
        this.power = power;
        this.selfOnly = selfOnly;
        this.special = special;
    }
}
