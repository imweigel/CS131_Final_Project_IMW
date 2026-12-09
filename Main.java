
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		Scanner reader = new Scanner(System.in);
		
		Player player = new Player();
		
		Enemy enemy = new Skeleton();
		
		System.out.println("Welcome to The Dark Wizard's Tower");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
		}
		System.out.println("Background: You live in the peaceful realm of Serdania. 1000 years ago an evil magic corrupted a wizard.");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
		}
		System.out.println("");
		System.out.println("The now Dark Wizard went on a rampage and ravage most of the land, but a legendary warrior struck him down.");
		try {
			Thread.sleep(2000);
		} catch (InterruptedException e) {
			
		}
		System.out.println("");
		System.out.println("Now, 1000 years later, he has returned will you be able to follow in the legendary warrior's footsteps and climb the Dark Wizard's Tower and slay him again?");
		System.out.println("PRESS ENTER TO CONTINUE");
		reader.nextLine();

		for (int i = 1; i <= 10; i++) {
			
			System.out.println("");
			System.out.println("Floor: " + i);
			System.out.println("");
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e1) {
				
			}
			
			if (i % 5 == 0) {
				System.out.println("You feel the presence of a formiddable foe!");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e2) {
					
				}
			}
			if (i == 1) {
				enemy = new Skeleton();
			}
			if (i == 2) {
				enemy = new GiantSkeleton();
			}
			if (i == 3) {
				enemy = new Goblin();
			}
			if (i == 4) {
				enemy = new Orc();
			}
			if (i == 5) {
				enemy = new Minotaur();
			}
			if (i == 6) {
				enemy = new Troll();
			}
			if (i == 7) {
				enemy = new Chimera();
			}
			if (i == 8) {
				enemy = new Demon();
			}
			if (i == 9) {
				enemy = new Dragon();
			}
			if (i == 10) {
				enemy = new DarkWizard();
			}
			if (i < 10) {
				System.out.println("A " + enemy.getSpecies() + " appeared!");
			}
			if (i == 10) {
				System.out.println("The " + enemy.getSpecies() + " stands before you. Finish this!");
				
			}
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e3) {
				
			}
		
			while (!player.isDead() && !enemy.isDead()) {
				System.out.println("---------------------------------------------------------------------------------------");
				System.out.println("");
				System.out.println(enemy.toString());
				System.out.println("");
				System.out.println(player.toString());
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e4) {
					
				}
				System.out.println("What would you like to do? (1 = Attack  2 = Heal  3 = Magic  4 = Run away)");
				String choice = reader.nextLine();
				if (choice.equals("1")) {
					int playerDamage = (player.attack() / enemy.getDef());
					enemy.takeDamage(playerDamage);
					System.out.println("You attacked the enemy for " + playerDamage + " damage!");
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e5) {
						
					}
					System.out.println("");
				}
				else if (choice.equals("2")) {
					if (player.getPotions() >= 1 && player.getHP() < player.getMaxHP()) {
						player.usePotion();
					}
					else if (player.getHP() >= player.getMaxHP()) {
						System.out.println("Your health is already full! Try something else!");
						try {
							Thread.sleep(1000);
						} catch (InterruptedException e6) {
							
						}
						continue;
					}
					else {
						System.out.println("You have no more potions! Try something else!");
						try {
							Thread.sleep(1000);
						} catch (InterruptedException e7) {
							
						}
						continue;
					}
				}
				else if (choice.equals("3")) {
					int magic = player.magic();
					if (magic > 0) {
						int magicDamage = magic / enemy.getDef();
						enemy.takeDamage(magicDamage);
						System.out.println("Success! You cast a spell and deal " + magicDamage + " damage!");
						try {
							Thread.sleep(1000);
						} catch (InterruptedException e8) {
							
						}
					}
					else if (magic == 0) {
						System.out.println("Failure! You attempted to cast a spell and nothing happened!");
						try {
							Thread.sleep(1000);
						} catch (InterruptedException e9) {

						}
						System.out.println("");
					}
				}
				else if (choice.equals("4")) {
					System.out.println("You ran away! Your adventure ends here.");
					System.exit(0);
				}
				/*else if (choice.equals("5")) {
					System.out.println("Dealt 9999 damage.");
					enemy.takeDamage(9999);
				}*/
				else {
					System.out.println("You must select a valid option. Try again.");
					System.out.println("");
					try {
						Thread.sleep(1000);
					} catch (InterruptedException e10) {
						
					}
					continue;
				}
				if (!enemy.isDead()) {
					int enemyDamage = (enemy.attack() / player.getDef());
					if (enemyDamage == 0) {
						enemyDamage = 1;
					}
					if (enemyDamage > 0) {
						player.takeDamage(enemyDamage);
						System.out.println("The " + enemy.getSpecies() + " hit you for " + enemyDamage + " damage!");
						System.out.println("");
						try {
							Thread.sleep(1000);
						} catch (InterruptedException e11) {

						}
					}
				}
			}
			if (enemy.isDead()) {
				System.out.println("You depleted the " + enemy.getSpecies() + "'s HP! YOU WIN!");
				System.out.println("You earned " + enemy.getXPGranted() + "XP!");
				player.setXP(player.getXP() + enemy.getXPGranted());
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e12) {
					
				}
				System.out.println("");
			}
			if (player.isDead()) {
				System.out.println("Your HP has depleted! YOU LOSE!");
				try {
					Thread.sleep(1000);
				} catch (InterruptedException e13) {
					
				}
				System.out.println("");
				System.exit(0);
			
			}
			while (player.getXP() >= 10 + (int)(player.getLvl() / 2)) {
				player.levelUp();
				player.setXP(player.getXP() - 10);
			}	
		}
		
		reader.close();
		System.out.println("CONGRATULATIONS! You have been the Dark Wizard and brought peace to the land of Serdania!");
	}
}
