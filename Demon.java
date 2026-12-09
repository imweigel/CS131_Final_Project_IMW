
public class Demon extends StrongEnemy{

	public Demon() {
		hp = 200;
		maxHP = 200;
		atk = 45;
		def = 30;
		lvl = 16;
		species = "Demon";
		xpGranted = (int)(Math.random() * (45 - 35 + 1) + 35);
		heals = 0;
	}
	
	@Override
	public int attack() {
		if (hp >= (int)(maxHP * 0.8)) {
			return super.attack();
		}
		else {
			double chance = Math.random();
			if (chance >= 0.7 && heals < 3) {
				System.out.println("The " + species + " is using a life steal attack!");
				super.heal();
				return super.attack();
			}
			else if (chance >= 0.35) {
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
