package otsumami.model.character;

import otsumami.controller.Battle;
import otsumami.model.skill.Move;

public class Chocora extends SnackMonster {

	public Chocora(){
	super("チョコラ", "スイーツ", 105, new Move[] {
		    new Move("追いショコラ", "スイーツ", 16, false, false),
		    new Move("テンパリング", "スイーツ", 13, true, true),
		    new Move("禁断のカカオ", "スイーツ", 0, true, false)
		});
	}
	


	@Override
	public void tacticalTurn(Battle battle, SnackMonster player, int round) {
	    int gap = player.getTasteScore() - getTasteScore();

	    // 負けているときにテンパリング
	    if (!isSpecialUsed() &&
	            (gap >= 55 || (round >= 2 && gap >= 25) || (round == 3 && gap > 0))) {
	        battle.useMove(this, this, player, getMoves()[1]);
	        return;
	    }

	    // 追いショコラで稼げる目安
	    Move normalMove = getMoves()[0];
	    int normalGain = Math.round(normalMove.getPower() * 1.5f);
	    if (player.getName().equals("カラアゲン")) {
	        normalGain = normalMove.getPower() * 2;
	    }

	    // 最終ラウンドのギャンブル
	    if (round == 3 && gap > normalGain && gap < 45) {
	        battle.useMove(this, this, player, getMoves()[2]);
	    } else if (player.getName().equals("カラアゲン")) {
	        battle.useMove(this, player, player, normalMove);
	    } else {
	        battle.useMove(this, this, player, normalMove);
	    }
	}
}