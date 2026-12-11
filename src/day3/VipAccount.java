package day3;

public class VipAccount extends Account {

    private final int bonusRate;

    public VipAccount(String name, int point, int bonusRate){
        super(name, point);
        this.bonusRate = bonusRate;
    }

    public VipAccount(String name, int point){
        this(name, point, 0);
    }

    @Override
    public boolean addPoint(int amount) {
        if (amount <= 0) return false;

        long total = amount + (long) amount * bonusRate / 100;
        if (total > MAX_POINT) return false;

        return super.addPoint((int) total);
    }

    @Override
    public void show(){
        System.out.print("[VIP] ");
        super.show();
    }

    public int getBonusRate() {return bonusRate;}
}
