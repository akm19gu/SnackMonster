package otsumami;

import java.util.Random;

public class Battle {

	Random luck = new Random(); // 通常技の威力変動とギャンブル判定

	public void enemyTurn(SnackMonster enemy, SnackMonster player, Random rand, int round) {

	    // 50%で戦術モード：おつモンそれぞれの戦い方にまかせる
	    if (rand.nextInt(10) < 5) {
	        System.out.println("敵のターン！");
	        enemy.tacticalTurn(this, player, round);
	        return;
	    }

	    // 50%でランダムモード
	    Move enemyMove;
	    SnackMonster enemyTarget;

	    do {
	        int index = rand.nextInt(enemy.getMoves().length);
	        enemyMove = enemy.getMoves()[index];
	    } while (enemyMove.special && enemy.isSpecialUsed());

	    if (enemyMove.selfOnly) {
	        enemyTarget = enemy;
	    } else if (enemyMove.name.equals("ウスターソースをかける")) {
	        enemyTarget = player;
	    } else if (rand.nextInt(2) == 0) {
	        enemyTarget = enemy;
	    } else {
	        enemyTarget = player;
	    }

	    System.out.println("敵のターン！");
	    useMove(enemy, enemyTarget, player, enemyMove);
	}

	public void useMove(SnackMonster user, SnackMonster target, SnackMonster opponent, Move move) {

		// 自分専用技の使用制限
		if (move.selfOnly && user != target) {
			System.out.println("この技は自分にしか使えない！");
			return;
		}

		// 必殺技は1バトル1回だけ（3匹とも各1種類）
		if (move.special && user.isSpecialUsed()) {
			System.out.println("必殺技はもう使い切った！");
			return;
		}
		if (move.special) {
			user.markSpecialUsed();
		}

		System.out.println(user.getName() + "の「" + move.name + "」！");

		// チョコラのギャンブル技：1/2の確率で +45 または -15
		if (move.name.equals("禁断のカカオ")) {
			if (luck.nextInt(2) == 0) {
				user.addTaste(45);
				System.out.println("大成功！ 禁断のカカオが奇跡の味に！ +45点！");
			} else {
				user.addTaste(-15);
				System.out.println("大失敗！ 味が崩壊した！ -15点！");
			}
			return;
		}

		// チョコラの逆転必殺技：相手との点差で得点が変わる
		//        opponentは技の使用者にとっての相手を見る変数
		if (move.name.equals("テンパリング")) {
			int gap = opponent.getTasteScore() - user.getTasteScore();
			int bonus;
			if (gap <= 0) {
				bonus = 20;
			} else if (gap <= 20) {
				bonus = 40;
			} else if (gap <= 50) {
				bonus = 60;
			} else {
				bonus = 80;
			}
			user.addTaste(bonus);
			System.out.println("逆転のテンパリング！ おいしさが" + bonus + "点アップ！");
			return;
		}

		// 通常技は基本威力から -5〜+5 だけ変動する
		// 必殺技は威力固定（絶妙な塩ゆで／ウスターソース）
		int power = move.power;
		if (!move.special) {
			power += luck.nextInt(10) - 5;
			//            System.out.println("今回の威力：" + power + "（基本威力：" + move.power + "）");
		}

		// 好相性
		boolean good = (target.getType().equals(move.type) ||
				(target.getType().equals("塩") && move.type.equals("辛")) ||
				(target.getType().equals("揚げ") && move.type.equals("塩")) ||
				(target.getType().equals("揚げ") && move.type.equals("酸味")) ||
				(target.getType().equals("辛") && move.type.equals("酸味")) ||
				(target.getType().equals("辛") && move.type.equals("ソース")) ||
				(target.getType().equals("スイーツ") && move.type.equals("塩")));

		// 弱点：酸味が塩・スイーツに強い、という相性を追加
		boolean weak = ((target.getType().equals("塩") && move.type.equals("ソース")) ||
				(target.getType().equals("塩") && move.type.equals("酸味")) ||
				(target.getType().equals("揚げ") && move.type.equals("スイーツ")) ||
				(target.getType().equals("辛") && move.type.equals("スイーツ")) ||
				(target.getType().equals("スイーツ") && move.type.equals("辛")) ||
				(target.getType().equals("スイーツ") && move.type.equals("ソース")) ||
				(target.getType().equals("スイーツ") && move.type.equals("酸味")));

		// おいしさを計算
		if (user == target && good) {

			// 自分用good：1.5倍加算
			target.addTaste(Math.round(power * 1.5f));
			System.out.println("デリシャス！ " + target.getName() + "はとてもおいしくなった！");

		} else if (user == target && !weak) {

			// 自分用ふつう：1倍加算
			target.addTaste(power);
			System.out.println(target.getName() + "はおいしくなった！");

		} else if (user != target && weak) {

			// 相手用weak：2倍減算
			target.addTaste( - power * 2);
			System.out.println("こうかはばつぐんだ！");
			System.out.println(target.getName() + "は味がめちゃめちゃになった！");

		} else if (user != target && good) {

			// 相手用good：1倍加算
			target.addTaste(power);
			System.out.println("はおつー！ なんと相手がおいしくなってしまった！");

		} else {

			// その他：1倍減算
			target.addTaste(-power);
			if (user == target) {
				System.out.println("そんなあ！" + target.getName() + "はまずくなった！");
			} else {
				System.out.println(target.getName() + "はまずくなった！");
			}
		}
	}
}
