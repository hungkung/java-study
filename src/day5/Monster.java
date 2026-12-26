package day5;

public class Monster implements Damageable {
    private final String name;
    private int hp;
    private final int power;

    public Monster(String name, int hp, int power) {
        this.name = name;
        this.hp = hp;
        this.power = power;
    }

    public void attack(Damageable target) {
        System.out.println(name + " attacks " + target.getName() + " (" + power + ")");
        target.takeDamage(power);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void takeDamage(int amount) {
        hp -= amount;
        if (hp > 0)
            System.out.println(name + " HP " + hp);
        else{
            hp = 0;
            System.out.println(name + " HP 0 (defeated)");
        }
    }

    @Override
    public boolean isDead() {
        return hp <= 0;
    }
}