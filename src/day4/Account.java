package day4;

public class Account {
    public static final int MAX_POINT = 1_000_000;
    private static int accountNum = 0;
    private final int id;
    private final String name;
    private int point;


    public Account(String name, int point){
        this.name = name;
        this.point = point;
        accountNum++;
        this.id = accountNum;
    }

    public Account(String name){
        this(name, 0);
    }

    public boolean addPoint(int point){
        if (point > 0 && point <= MAX_POINT - this.point) {
            //this.point를 MAX에서 뺀 이유는 만약 point + this.point 하게 되면 21억 이상 숫자 넣으면 오버플로우되서 마이너스가 되서 통과되기 때문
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

    @Override
    public String toString(){
        return id + " " + name + " : " + point;
    }

    @Override
    public boolean equals(Object o){
        if (o instanceof Account other){
            return id == other.id;
        }
        return false;
    }

    @Override
    public int hashCode(){
        return id;
    }

    public static int getTotalCount() {return accountNum;}
    public int getPoint(){return point;}
    public String getName(){return name;}
    public int getId(){return id;}
}
