package day1;

//TIP 코드를 <b>실행</b>하려면 <shortcut actionId="Run"/>을(를) 누르거나
// 에디터 여백에 있는 <icon src="AllIcons.Actions.Execute"/> 아이콘을 클릭하세요.
public class Main {
    public static void main(String[] args) {
        Account kim = new Account("Kim");
        kim.addPoint(100);
        System.out.println(kim.usePoint(30));
        System.out.println(kim.usePoint(200));
        kim.show();
    }
}

class Account{
    int point;
    String name;

    Account(String name){
        this(name, 0);
    }

    Account(String name, int point){
        this.name = name;
        this.point = point;
    }

    boolean usePoint(int use){
        if (point >= use){
            point -= use;
            return true;
        }
        return false;
    }

    void addPoint(int add){
        point += add;
    }

    void show(){
        System.out.println(name + " : " + point);
    }
}