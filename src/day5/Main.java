package day5;

public class Main {
    public static void main(String[] args) {
        Hero knight = new Hero("Knight", 100, new Sword());
        Monster slime = new Monster("Slime", 40, 12);
        Box box = new Box();
        Item potion = new Potion(15, 1);
        Item shield = new Shield(5, 1);

        System.out.println("== battle");
        knight.attack(slime);
        slime.attack(knight);
        shield.use(knight);
        slime.attack(knight);
        potion.use(knight);
        potion.use(knight);

        System.out.println("== change weapon");
        knight.equip(new Staff());
        knight.attack(slime);
        knight.attack(slime);

        System.out.println("== box");
        knight.attack(box);
        knight.attack(box);

        System.out.println("== result");
        Damageable[] all = { knight, slime, box };
        for (Damageable d : all) {
            System.out.println(d.getName() + " down: " + d.isDead());
        }
    }
}