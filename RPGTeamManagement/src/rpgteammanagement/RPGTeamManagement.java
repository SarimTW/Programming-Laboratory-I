package rpgteammanagement;

public class RPGTeamManagement {
    
    public static void main(String[] args) {
        System.out.println("--- 1. TESTING INVALID INPUTS & CHARACTER CREATION ---");
        Warrior warrior = new Warrior("Arthur", 10, 200, 30);
        Mage mage = new Mage("Merlin", 12, 120, 60);
        Healer healer = new Healer("Elara", 8, 110, 25);
        Warrior invalidLevelChar = new Warrior("Rookie", 150, -50, 10); // Geçersiz level ve maxHealth testi

        Team team = new Team();
        team.addCharacter(warrior);
        team.addCharacter(mage);
        team.addCharacter(healer);
        team.addCharacter(invalidLevelChar);
        
        team.addCharacter(new Mage("Arthur", 5, 100, 40));

        System.out.println("\n--- 2. INITIAL TEAM DISPLAY ---");
        team.displayTeam();
        
        Warrior golem = new Warrior("Golem", 20, 450, 40);
        System.out.println("\nEnemy Appears:");
        golem.getCharacterInfo();
        
        for (int round = 1; round <= 2; round++) {
            System.out.println("\n--- ROUND " + round + " ---");
            team.attackAll(golem);
            System.out.println("Golem remaining HP: " + golem.getHealth() + "/" + golem.getMaxHealth());

            if (golem.isAlive()) {
                int dmg1 = golem.attack(warrior);
                System.out.println(golem.getName() + " attacks " + warrior.getName() + " for " + dmg1 + " damage!");
                int dmg2 = golem.attack(mage);
                System.out.println(golem.getName() + " attacks " + mage.getName() + " for " + dmg2 + " damage!");
            }

            team.healTeam();
        }

        System.out.println("\n--- 3. SEARCH, REMOVE & FINAL DISPLAY ---");
        GameCharacter searched = team.findByName("Merlin");
        if (searched != null) {
            System.out.println("Found character: " + searched.getName());
            searched.getCharacterInfo();
        } else {
            System.out.println("Character not found.");
        }

        team.removeCharacter("Rookie");
        team.displayTeam();
    }
}