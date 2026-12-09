
public class Minotaur extends Boss{
	
	private int mult;
	
	public Minotaur() {
		hp = 70;
		maxHP = 70;
		atk = 8;
		def = 6;
		lvl = 10;
		species = "Minotaur";
		xpGranted = (int)(Math.random() * (30 - 20 + 1) + 20);
		mult = 1;
		heals = 0;
	}
	
	@Override
	public int getDef() {
		return def * mult;
	}
	
	@Override
	public int attack() {
		mult = 1;
		if (hp >= 0.75) {
			return super.attack();
		}
		else if (hp >= (int)(0.5 * maxHP) && mult < 2) {
			int chance = (int)(Math.random() * 3 + 1);
			if (chance == 3) {
				System.out.println("The " + species + " readies his defenses!");
				mult++;
				return -1;
			}
			else {
				return super.attack();
			}
		}
		else {
			int chance = (int)(Math.random() * 8 + 1);
			if (chance <= 3) {
				return super.attack();
			}
			else if (chance <= 6) {
				if (heals < 3) {
					super.heal();
					heals++;
					return -1;
				}
				else {
					return super.attack();
				}
			}
			else {
				if (mult < 2) {
					System.out.println("The " + species + " readies his defenses!");
					mult++;
					return -1;
				}
				else {
					return super.attack();
				}
			}
		}
		
	}
}
