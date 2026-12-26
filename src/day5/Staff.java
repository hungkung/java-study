package day5;

public class Staff implements Weapon {
    private final String name = "Staff";
    private final int damage = 15;

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getDamage() {
        return this.damage;
    }
}