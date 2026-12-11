package day3;

public class Main {
    public static void main (String[] args){
        Account kim = new Account("Kim");
        VipAccount lee = new VipAccount("Lee", 0, 10);

        System.out.println(kim.addPoint(100));
        System.out.println(lee.addPoint(100));
        System.out.println(lee.usePoint(50));
        System.out.println(lee.addPoint(-5));
        System.out.println(lee.getName() + " " + lee.getPoint() + " " + lee.getBonusRate());

        kim.show();
        lee.show();
        System.out.println("total: " + Account.getTotalCount());
    }
}
