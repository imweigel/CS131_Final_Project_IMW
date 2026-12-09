
public class WeakEnemy extends Enemy{

	public WeakEnemy() {
			hp = 1;
			maxHP = 1;
			atk = 1;
			def = 1;
			lvl = 1;
			species = "Weak Enemy";
			xpGranted = 0;
			heals = 0;
	}
	
	@Override
	public int attack() {
		int damage = (int)((atk * lvl * (Math.random() * 1 + 0.5)));
		if (damage > 0) {
			return damage;
		}
		else {
			return 1;
		}
	}

	@Override
	public void heal() {
		int healAmount = (int)((Math.random() * (int)(maxHP / 3)) + 4);
		hp = hp + healAmount;
		if (hp > maxHP) {
			hp = maxHP;
		}
		System.out.println("The " + species + " healed themselves for " + healAmount + " HP and is now at " + hp + " HP.");
	}
}
