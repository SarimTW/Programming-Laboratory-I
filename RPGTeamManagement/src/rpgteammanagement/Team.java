package rpgteammanagement;

import java.util.ArrayList;

public class Team {
    private ArrayList<GameCharacter> characters = new ArrayList<>();

    public void addCharacter(GameCharacter character) {
        if (character == null) {
            return;
        }
        if (findByName(character.getName()) != null) {
            System.out.println("Error: There is already a character named '" + character.getName() + "' in the team.");
            return;
        }
        characters.add(character);
        System.out.println(character.getName() + " joined the team.");
    }

    public void removeCharacter(String name) {
        for (int i = 0; i < characters.size(); i++) {
            if (characters.get(i).getName().equalsIgnoreCase(name)) {
                System.out.println(characters.get(i).getName() + " was removed from the team.");
                characters.remove(i);
                return;
            }
        }
        System.out.println("There is no character with the name '" + name + "'.");
    }

    public GameCharacter findByName(String name) {
        for (GameCharacter c : characters) {
            if (c.getName().equalsIgnoreCase(name)) {
                return c;
            }
        }
        return null;
    }

    public void attackAll(GameCharacter target) {
        if (target == null || !target.isAlive()) {
            System.out.println("Target is already defeated!");
            return;
        }
        for (GameCharacter c : characters) {
            if (c.isAlive() && c instanceof Attacker) {
                int dealt = ((Attacker) c).attack(target);
                System.out.println(c.getName() + " attacks " + target.getName() + " for " + dealt + " damage!");
            }
        }
    }

    public void healTeam() {
        for (GameCharacter c : characters) {
            if (c.isAlive() && c instanceof Supporter) {
                GameCharacter lowestTarget = null;
                double lowestRatio = Double.MAX_VALUE;

                for (GameCharacter member : characters) {
                    if (member.isAlive()) {
                        double ratio = (double) member.getHealth() / member.getMaxHealth();
                        if (ratio < lowestRatio) {
                            lowestRatio = ratio;
                            lowestTarget = member;
                        }
                    }
                }

                if (lowestTarget != null) {
                    int healed = ((Supporter) c).heal(lowestTarget);
                    System.out.println(c.getName() + " heals " + lowestTarget.getName() + " for " + healed + " HP!");
                }
            }
        }
    }

    public int getTotalPower() {
        int total = 0;
        for (GameCharacter c : characters) {
            if (c.isAlive()) {
                total += c.calculatePower();
            }
        }
        return total;
    }

    public void displayTeam() {
        System.out.println("=== TEAM ROSTER (Total Alive Power: " + getTotalPower() + ") ===");
        if (characters.isEmpty()) {
            System.out.println("Team is empty.");
            return;
        }
        for (GameCharacter c : characters) {
            c.getCharacterInfo();
        }
        System.out.println("===========================================");
    }
}