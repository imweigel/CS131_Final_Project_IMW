
public class Dragon extends StrongEnemy{

	public Dragon() {
		hp = 250;
		maxHP = 250;
		atk = 55;
		def = 45;
		lvl = 20;
		species = "Dragon";
		xpGranted = (int)(Math.random() * (65 - 60 + 1) + 60);
		heals = 0;
	}
	
	public int fireBreath() {
		System.out.println("The " + species + " used its fire breath!");
		int damage = (int)((2 * atk * lvl * (Math.random() + 0.5)));
		return damage;
	}
	
	@Override
	public int attack() {
		if (hp >= (int)(maxHP * 0.4)) {
			return super.attack();
		}
		else {
			double chance = Math.random();
			if (chance >= 0.66) {
				return fireBreath();
			}
			else if (chance >= 0.33 && heals < 3) {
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
