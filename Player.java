
public class Player {

	private int hp;
	private int maxHP;
	private int potions;
	private int atk;
	private int def;
	private int lvl;
	private int xp;
	
	public Player() {
		hp = 30;
		maxHP = 30;
		potions = 5;
		atk = 10;
		def = 5;
		lvl = 1;
	}
	
	public int getHP() {
		return hp;
	}
	
	public int getMaxHP() {
		return maxHP;
	}
	
	public int getPotions() {
		return potions;
	}
	
	public int getAtk() {
		return atk;
	}
	
	public int getDef() {
		return def;
	}
	
	public int getLvl() {
		return lvl;
	}
	
	public int getXP() {
		return xp;
	}
	
	public void setHP(int hp) {
		this.hp = hp;
	}
	
	public void setMaxHP(int maxHP) {
		this.maxHP = maxHP;
	}
	
	public void setPotions(int potions) {
		this.potions = potions;
	}
	
	public void setAtk(int atk) {
		this.atk = atk;
	}
	
	public void setDef(int def) {
		this.def = def;
	}
	
	public void setLvl(int lvl) {
		this.lvl = lvl;
	}
	
	public void setXP(int xp) {
		this.xp = xp;
	}
	
	public int attack() {
		int damage = (int)((2 * atk * lvl * (Math.random() + 0.5)));
		//System.out.println(damage);
		
		return damage;
	}
	
	public boolean isDead() {
		if (hp <= 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public void takeDamage(int damage) {
		hp = hp - damage;
	}
	
	public void levelUp() {
		lvl++;
		maxHP = maxHP + 10;
		hp = maxHP;
		potions++;
		atk = atk + 5;
		def = def + 3;
		System.out.println("You level up!");
		System.out.println("+10HP, +5 atk, +3 def, + 1 potion");
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {

		}
	}
	
	public void usePotion() {
		potions--;
		int minHeal = (int)(maxHP * 0.25);
		int maxHeal = (int)(maxHP * 0.75);
		int heal = (int)(Math.random() * (maxHeal - minHeal + 1) + minHeal);
		hp = heal + hp;
		if (hp > maxHP) {
			hp = maxHP;
		}
		System.out.println("You healed for " + heal + " HP!");
	}
	
	public int magic() {
		double lvlChance = (double)(lvl / 10);
		double magicChance = Math.random() + lvlChance;
		int mult = (int)(Math.random() * ((lvl + 1)  - (lvl - 1) + 1) + (lvl - 1));
		if (mult < 3) {
			mult = 3;
		}
		if (mult > 5) {
			mult = 5;
		}
		
		if(magicChance >= 0.5) {
			int magicDamage = (int)(mult * atk * lvl * (Math.random() * 1 + 0.5));
			return magicDamage;
		}
		else if (magicChance >= 0.25){
			return 0;
		}
		else {
			int magicDamageToSelf = (int)((mult / 2) * atk * lvl * (Math.random() * 1 + 0.5) / def);
			takeDamage(magicDamageToSelf);
			System.out.println("Failure! You cast a spell and hit yourself for " + magicDamageToSelf + " damage!");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {

			}
			System.out.println("");
			return -1;
		}
	}
	
	@Override
	public String toString() {
		String str = "Player HP: " + hp + 
				", Potions: " + potions + 
				", ATK: " + atk + 
				", DEF: " + def + 
				", LVL: " + lvl;
		return str;
	}
}