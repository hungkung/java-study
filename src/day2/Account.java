package day2;

public class Account {
    public static final int MAX_POINT = 1_000_000;
    private static int accountNum = 0;
    private final int id;
    private final String name;
    private int point;


    Account(String name, int point){
        this.name = name;
        this.point = point;
        accountNum++;
        this.id = accountNum;
    }

    Account(String name){
        this(name, 0);
    }

    public boolean addPoint(int point){
        if (point > 0 && point <= MAX_POINT - this.point) {
            this.point += point;
            return true;
        }
        return false;
    }
    public boolean usePoint(int point){
        if (point > 0 && (this.point - point) >= 0) {
            this.point -= point;
            return true;
        }
        return false;
    }

    public void show(){
        System.out.println(id + " " + name + " : " + point);
    }

    public static int getTotalCount() {return accountNum;}
    public int getPoint(){return point;}
    public String getName(){return name;}
    public int getId(){return id;}
}
