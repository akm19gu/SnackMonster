package otsumami.model.character;

import otsumami.controller.Battle;
import otsumami.model.skill.Move;

public class Edamamen extends SnackMonster {

    public Edamamen() {
        super("エダマメン", "塩", 120, new Move[] {
            new Move("塩を振る", "塩", 15, false, false),
            new Move("七味を振る", "辛", 18, false, false),
            new Move("絶妙な塩ゆで", "塩", 25, true, true)
        });
    }

    @Override
    public void tacticalTurn(Battle battle, SnackMonster player, int round) {
        int gap = player.getTasteScore() - getTasteScore();

        if (!isSpecialUsed() && (round == 3 || gap >= 30)) {
            battle.useMove(this, this, player, getMoves()[2]);
        } else if (player.getName().equals("チョコラ") && gap >= 20) {
            battle.useMove(this, player, player, getMoves()[1]);
        } else {
            battle.useMove(this, this, player, getMoves()[1]);
        }
    }
}