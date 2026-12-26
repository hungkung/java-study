package day5;

public interface Damageable {
    String getName();
    void takeDamage(int amount);
    boolean isDead();
}