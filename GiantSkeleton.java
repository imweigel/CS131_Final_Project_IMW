
public class GiantSkeleton extends WeakEnemy{

	public GiantSkeleton() {
		hp = 40;
		maxHP = 40;
		atk = 5;
		def = 3;
		lvl = 3;
		xpGranted = (int)(Math.random() * (8 - 4 + 1) + 4);;
		species = "Giant Skeleton";
		heals = 0;
	}
	
	@Override
	public int attack() {
		if (hp >= (int)(0.5 * maxHP)) {
			return super.attack();
		}
		else {
			double chance = Math.random();
			if (chance >= 0.5 && heals < 3) {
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
