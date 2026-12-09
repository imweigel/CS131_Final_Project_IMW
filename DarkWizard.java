
public class DarkWizard extends Boss{
	
	private boolean strongAttack;

	public DarkWizard() {
		hp = 300;
		maxHP = 300;
		atk = 90;
		def = 70;
		lvl = 25;
		species = "Dark Wizard";
		xpGranted = 0;
		heals = 0;
	}
	
	public int magic() {
		System.out.println("The " + species + " casted a spell!");
		int damage = (int)((2 * atk * lvl * (Math.random() + 0.5)));
		return damage;
	}
	
	public void shield() {
		System.out.println("The " + species + " casted a spell that projects a shield!");
		System.out.println("The " + species + " will now take less damage for a turn!");
		def = 80;
	}
	
	public void charge() {
		System.out.println("The " + species + " is charging up for a strong attack!");
		strongAttack = true;
	}

	@Override
	public int attack() {
		def = 70;
		if (strongAttack) {
			strongAttack = false;
			return (int)(super.attack() * 1.5);
		}
		if (hp >= (int)(maxHP + 0.9)) {
			return super.attack();
		}
		else {
			double chance = Math.random();
			if (chance >= 0.9) {
				return magic();
			}
			else if (chance >= 0.75) {
				shield();
				return -1;
			}
			else if (chance >= 0.6) {
				charge();
				return -1;
			}
			else if (chance >= 0.45 && heals < 3) {
				System.out.println("The " + species + " uses a life steal spell!");
				super.heal();
				heals++;
				return super.attack();
			}
			else if (chance >= 0.3 && heals < 3) {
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
