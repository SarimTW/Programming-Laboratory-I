package rpgteammanagement;

public class Healer extends GameCharacter implements Supporter {
    private int healAmount;

    public Healer(String name, int level, int maxHealth, int healAmount) {
        super(name, level, maxHealth);
        this.healAmount = Math.max(0, healAmount);
    }

    public int getHealAmount() {
        return healAmount;
    }

    @Override
    public void getCharacterInfo() {
        System.out.println("[Healer] Name: " + getName()
                + " | Level: " + getLevel()
                + " | HP: " + getHealth() + "/" + getMaxHealth()
                + " | Heal Amount: " + healAmount
                + " | Power: " + calculatePower()
                + " | Status: " + (isAlive() ? "Alive" : "Defeated"));
    }

    @Override
    public int calculatePower() {
        return getLevel() * 5 + healAmount;
    }

    @Override
    public int heal(GameCharacter target) {
        if (!this.isAlive() || target == null || !target.isAlive()) {
            return 0;
        }
        return target.restoreHealth(healAmount + getLevel());
    }
}