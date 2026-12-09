
public class Enemy {
	
	protected int hp;
	protected int maxHP;
	protected int atk;
	protected int def;
	protected int lvl;
	protected int xpGranted;
	protected String species;
	protected int heals;
	
	public Enemy() {
		hp = 1;
		maxHP = 1;
		atk = 1;
		def = 1;
		lvl = 1;
		species = "Enemy";
		heals = 0;
	}
	
	public Enemy(int hp, int atk, int def, int lvl) {
		this.hp = hp;
		maxHP = hp;
		this.atk = atk;
		this.def = def;
		this.lvl = lvl;
		species = "Enemy";
		heals = 0;
		
	}
	
	public int getHP() {
		return hp;
	}
	
	public int getMaxHP() {
		return maxHP;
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
	
	public int getXPGranted() {
		return xpGranted;
	}
	
	public String getSpecies() {
		return species;
	}
	
	public void setHP(int hp) {
		this.hp = hp;
	}
	
	public void setMaxHP(int maxHP) {
		this.maxHP = maxHP;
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
	
	public void setXPGranted(int xpGranted) {
		this.xpGranted = xpGranted;
	}
	
	public void setSpecies(String species) {
		this.species = species;
	}
	
	public void takeDamage(int damage) {
		hp = hp - damage;
	}
	
	public int attack() {
		int damage = (int)((atk * lvl * (Math.random() * 1 + 1)));
		return damage;
	}
	
	public void heal() {
		int healAmount = (int)((Math.random() * (int)(maxHP / 2)) + 5);
		hp = hp + healAmount;
		if (hp > maxHP) {
			hp = maxHP;
		}
		System.out.println("The " + species + " healed themselves for " + healAmount + " HP and is now at " + hp + " HP.");
	}
	
	public boolean isDead() {
		if (hp <= 0) {
			return true;
		}
		else {
			return false;
		}
	}
	
	@Override
	public String toString() {
		String str = species + " HP: " + hp + 
				", ATK: " + atk + 
				", DEF: " + def + 
				", LVL: " + lvl;
		return str;
	}
}
