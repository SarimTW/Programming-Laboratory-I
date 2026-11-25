package rpgteammanagement;

public class Mage extends GameCharacter implements Attacker, Supporter {
    private int mana;

    public Mage(String name, int level, int maxHealth, int mana) {
        super(name, level, maxHealth);
        this.mana = Math.max(0, mana);
    }

    public int getMana() {
        return mana;
    }

    @Override
    public void getCharacterInfo() {
        System.out.println("[Mage] Name: " + getName()
                + " | Level: " + getLevel()
                + " | HP: " + getHealth() + "/" + getMaxHealth()
                + " | Mana: " + mana
                + " | Power: " + calculatePower()
                + " | Status: " + (isAlive() ? "Alive" : "Defeated"));
    }

    @Override
    public int calculatePower() {
        return getLevel() * 8 + mana;
    }

    @Override
    public int attack(GameCharacter target) {
        if (!this.isAlive() || target == null || !target.isAlive()) {
            return 0;
        }
        if (mana < 20) {
            System.out.println(getName() + ": Mana is not enough to attack!");
            return 0;
        }
        int damage = calculatePower() / 3;
        mana -= 20;
        return target.takeDamage(damage);
    }

    @Override
    public int heal(GameCharacter target) {
        if (!this.isAlive() || target == null || !target.isAlive()) {
            return 0;
        }
        if (mana < 15) {
            System.out.println(getName() + ": Mana is not enough to heal!");
            return 0;
        }
        int healAmount = getLevel() * 2;
        mana -= 15;
        return target.restoreHealth(healAmount);
    }
}