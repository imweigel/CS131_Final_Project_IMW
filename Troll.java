
public class Troll extends StrongEnemy{
	
	int num;
	
	public Troll() {
		hp = 80;
		maxHP = 80;
		atk = 15;
		def = 10;
		lvl = 11;
		xpGranted = (int)(Math.random() * (30 - 25 + 1) + 25);
		species = "Troll";
		heals = 0;
	}
	
	@Override
	public int attack() {
		if (def < 12) {
			def = 10;
		}
		if (def > 12) {
			def = 4;
		}
		if (hp >= (int)(0.5 * maxHP)) {
			return super.attack();
		}
		else {
			double chance = Math.random();
			if (chance <= 0.1 && num < 2) {
				System.out.println("The " + species + " heightened its defenses and won't take damage on your next turn!");
				System.out.println("Luckily, the " + species + "'s defenses afterwards will drop severely!");
				num++;
				def = 99999999;
				return -1;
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