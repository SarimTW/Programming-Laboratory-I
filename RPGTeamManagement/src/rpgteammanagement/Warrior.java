package rpgteammanagement;

public class Warrior extends GameCharacter implements Attacker {
    private int armor;

    public Warrior(String name, int level, int maxHealth, int armor) {
        super(name, level, maxHealth);
        this.armor = Math.max(0, armor);
    }

    public int getArmor() {
        return armor;
    }

    @Override
    public int takeDamage(int damage) {
        if (!isAlive() || damage <= 0) {
            return 0;
        }
        int reducedDamage = damage - (armor / 2);
        if (reducedDamage < 1) {
            reducedDamage = 1;
        }
        return super.takeDamage(reducedDamage);
    }

    @Override
    public void getCharacterInfo() {
        System.out.println("[Warrior] Name: " + getName()
                + " | Level: " + getLevel()
                + " | HP: " + getHealth() + "/" + getMaxHealth()
                + " | Armor: " + armor
                + " | Power: " + calculatePower()
                + " | Status: " + (isAlive() ? "Alive" : "Defeated"));
    }

    @Override
    public int calculatePower() {
        return getLevel() * 10 + armor * 2;
    }

    @Override
    public int attack(GameCharacter target) {
        if (!this.isAlive() || target == null || !target.isAlive()) {
            return 0;
        }
        int damage = calculatePower() / 4;
        return target.takeDamage(damage);
    }
}