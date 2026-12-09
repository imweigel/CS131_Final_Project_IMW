
public class Orc extends WeakEnemy{

	private int mult;
	
	public Orc() {
		hp = 30;
		maxHP = 30;
		atk = 15;
		def = 8;
		lvl = 5;
		xpGranted = (int)(Math.random() * (15 - 10 + 1) + 10);
		species = "Orc";
		mult = 1;
		heals = 0;
	}
	
	@Override
	public int attack() {
		if (hp >= (int)(0.5 * maxHP)) {
			return super.attack() * mult;
		}
		else {
			double chance = Math.random();
			if (chance >= 0.5 && mult < 3) {
				if (mult == 1) {
					System.out.println("The " + species + " is charging up for a rampage!");
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {

					}
				}
				else {
					System.out.println("The " + species + " is charging up even further!");						
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e) {

					}
				}
				mult++;
				return -1;
			}
			else {
				return super.attack() * mult;
			}
		}
	}
}
