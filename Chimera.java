
public class Chimera extends StrongEnemy{

	public Chimera() {
		hp = 120;
		maxHP = 120;
		atk = 30;
		def = 25;
		lvl = 14;
		species = "Chimera";
		xpGranted = (int)(Math.random() * (35 - 30 + 1) + 30);
		heals = 0;
	}
	
	public int fireBreath() {
		System.out.println("The " + species + " used its fire breath!");
		int damage = (int)((2 * atk * lvl * (Math.random() + 0.5)));
		return damage;
	}
	
	@Override
	public int attack() {
		if (hp >= (int)(maxHP * 0.75)) {
			return super.attack();
		}
		else if (hp >= (int)(maxHP * 0.5)) {
			double chance = Math.random();
			if (chance <= 0.25) {
				return fireBreath();
			}
			else {
				return super.attack();
			}
		}
		else {
			double chance = Math.random();
			if (chance <= 0.25) {
				return fireBreath();
			}
			else if (chance <= 0.5 && heals < 3) {
				super.heal();
				heals++;
				return -1;
			}
			else {
				return super.attack();
			}
		}
	}
}
