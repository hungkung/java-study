package day5;

public class Box implements Damageable {
    private boolean broken = false;
    String name = "Box";


    @Override
    public String getName() {
        return name;
    }

    @Override
    public void takeDamage(int amount) {
        if (broken == true) {
            System.out.println("Box already broken");
            return;
        }

        broken = true;
        System.out.println("Box broken, item dropped");
    }

    @Override
    public boolean isDead() {
        return broken;
    }
}