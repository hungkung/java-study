package day5;

public class Hero implements Damageable {
    private final String name;
    private int hp;
    private int def = 0;
    private Weapon weapon;

    public Hero(String name, int hp, Weapon weapon) {
        this.name = name;
        this.hp = hp;
        this.weapon = weapon;
    }

    public void equip(Weapon weapon) {
        this.weapon = weapon;
        System.out.println(name + " equips " + weapon.getName());
    }

    public void attack(Damageable target) {
        System.out.println(name + " attacks " + target.getName() + " with " + weapon.getName() + " " + weapon.getDamage());
        target.takeDamage(weapon.getDamage());
    }

    public void heal(int amount) {
        hp += amount;
        System.out.println(name + " HP " + hp);
    }

    public void addDef(int amount) {
        def += amount;
        System.out.println(name + " DEF " + def);
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void takeDamage(int amount) {
        hp = hp - Math.max(amount - def, 0);
        if (hp < 0)
            hp = 0;
        System.out.println(name + " HP " + hp);
    }

    @Override
    public boolean isDead() {
        return hp <= 0;
    }
}