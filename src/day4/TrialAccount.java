package day4;

public class TrialAccount extends Account {

    private static final int TRIAL_LIMIT = 1_000;

    public TrialAccount(String name){
        super(name, 0);
    }

    @Override
    public boolean addPoint(int amount){
        if (amount <= 0 || amount > TRIAL_LIMIT - getPoint()) return false;
        return super.addPoint(amount);
    }

    @Override
    public String toString(){
        return "[TRIAL] " + super.toString();
    }
}
