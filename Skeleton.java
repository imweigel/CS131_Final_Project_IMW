
public class Skeleton extends WeakEnemy{

	public Skeleton() {
		hp = 20;
		maxHP = 20;
		atk = 4;
		def = 2;
		lvl = 2;
		xpGranted = (int)(Math.random() * (6 - 3 + 1) + 3);;
		species = "Skeleton";
	}
}