package day5;

public class Shield extends Item {
    private final int def;

    public Shield(int def, int count) {
        super("Shield", count);
        this.def = def;
    }

    @Override
    protected void effect(Hero hero) {
        hero.addDef(def);
    }
}