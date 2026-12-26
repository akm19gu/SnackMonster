
package otsumami.model.skill;

public class Move {

	private String name;
	private String type;
	private int power;
	private boolean selfOnly;
	private boolean special;

	public int getPower() {
		return power;
	}

	public boolean isSelfOnly() {
		return selfOnly;
	}

	public String getName() {
		return name;
	}

	public String getType() {
		return type;
	}

	public boolean isSpecial() {
		return special;
	}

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
