package day5;

// every item: same use steps, only the effect differs
public abstract class Item {
    private final String name;
    private int count;

    protected Item(String name, int count) {
        this.name = name;
        this.count = count;
    }

    public final void use(Hero hero) {
        if (count <= 0){
            System.out.println(name + ": none left");
            return;
        }
        effect(hero);
        count--;
        System.out.println(name + " left: " + count);
    }

    protected abstract void effect(Hero hero);
}