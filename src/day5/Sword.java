package day5;

public class Sword implements Weapon {
    private final String name = "Sword";
    private final int damage = 10;

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getDamage() {
        return this.damage;
    }
}