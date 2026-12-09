
public class Boss extends Enemy{

	public Boss() {
		hp = 1;
		maxHP = 1;
		atk = 1;
		def = 1;
		lvl = 1;
		species = "Boss";
		heals = 0;
	}
	
	@Override
	public int attack() {
		int damage = (int)((atk * lvl * (Math.random() * 1 + 2)));
		return damage;
	}
	
	@Override
	public void heal() {
		int healAmount = (int)((Math.random() * (int)(maxHP / 1.5)));
		if (healAmount > 100) {
			healAmount = 100;
		}
		hp = hp + healAmount;
		if (hp > maxHP) {
			hp = maxHP;
		}
		System.out.println("The " + species + " healed themselves for " + healAmount + " HP and is now at " + hp + " HP.");
	}
}
