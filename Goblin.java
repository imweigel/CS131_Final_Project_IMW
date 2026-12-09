
public class Goblin extends WeakEnemy{

	public Goblin() {
		hp = 30;
		maxHP = 30;
		atk = 8;
		def = 6;
		lvl = 4;
		xpGranted = (int)(Math.random() * (10 - 7 + 1) + 7);;
		species = "Goblin";
		heals = 0;
	}
	
	@Override
	public int attack() {
		if (hp >= (int)(0.5 * maxHP)) {
			return super.attack();
		}
		else {
			double chance = Math.random();
			if (chance <= 0.5) {
				return super.attack();
			}
			else if (chance <= 0.75) {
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
				int totalDamage = super.attack() + super.attack();
				System.out.println("The " + species + " moved so quick it attacked you twice!");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e) {

				}
				return totalDamage;
			}
		}
	}
}
