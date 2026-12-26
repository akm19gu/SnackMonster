package otsumami.model.character;

import otsumami.controller.Battle;
import otsumami.model.skill.Move;

public class Karaagen extends SnackMonster {

    public Karaagen() {
    	super("カラアゲン", "揚げ", 110, new Move[] {
    		    new Move("レモンを絞る", "酸味", 16, false, false),
    		    new Move("二度揚げ", "揚げ", 14, true, false),
    		    new Move("ウスターソースをかける", "ソース", 20, false, true)
        });
    }

    @Override
    public void tacticalTurn(Battle battle, SnackMonster player, int round) {
        int gap = player.getTasteScore() - getTasteScore();

        if (!isSpecialUsed() && (round == 3 || gap >= 30)) {
            battle.useMove(this, player, player, getMoves()[2]);
        } else if (gap <= -35) {
            battle.useMove(this, this, player, getMoves()[1]);
        } else {
            battle.useMove(this, player, player, getMoves()[0]);
        }
    }
}