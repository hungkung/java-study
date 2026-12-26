package day5;

public class Potion extends Item {
    private final int heal;

    public Potion(int heal, int count) {
        super("Potion", count);
        this.heal = heal;
    }

    @Override
    protected void effect(Hero hero) {
        hero.heal(heal);
    }
}