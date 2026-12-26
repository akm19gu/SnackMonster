package otsumami.model.character;

import otsumami.controller.Battle;
import otsumami.model.skill.Move;

public abstract class SnackMonster {
	private String name;
	private String type;
	private int tasteScore;
	private Move[] moves;
	private boolean specialUsed; // 必殺技を使用したか

	// コンストラクタ（子クラスが super(...) で呼ぶ）
	public SnackMonster(String name, String type, int tasteScore, Move[] moves) {
		this.name = name;
		this.type = type;
		this.tasteScore = tasteScore;
		this.moves = moves;
		this.specialUsed = false;
	}

	public String getName() {
		return name;
	}

	public int getTasteScore() {
		return tasteScore;
	}

	public void addTaste(int amount) {
		tasteScore += amount;
	}

	public String getType() {
		return type;
	}

	public Move[] getMoves() {
		return moves;
	}

	public boolean isSpecialUsed() {
		return specialUsed;
	}

	public void markSpecialUsed() {
		specialUsed = true;
	}

	// CPUのときの戦い方。中身は子クラスが書く
	public abstract void tacticalTurn(Battle battle, SnackMonster player, int round);
}