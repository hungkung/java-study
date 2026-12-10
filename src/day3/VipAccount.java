package day3;

public class VipAccount extends Account {

    private int bonus_rate;

    public VipAccount(String name, int point, int bonus_rate){
        super(name, point);
        this.bonus_rate = bonus_rate;
    }

    public VipAccount(String name, int point){
        super(name, point);
        bonus_rate = 0;
    }

    @Override
    public boolean addPoint(int point) {
        return super.addPoint(point);
    }
}
