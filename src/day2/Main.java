package day2;

public class Main {
    public static void main(String[] args) {
        Account kim = new Account("Kim");
        Account lee = new Account("Lee", 500);
        Account park = new Account("Park", 999_990);

        System.out.println(kim.addPoint(100));
        System.out.println(kim.addPoint(-50));
        System.out.println(kim.usePoint(30));
        System.out.println(kim.usePoint(1000));
        System.out.println(park.addPoint(20));
        System.out.println(park.addPoint(10));

        kim.show();
        lee.show();
        park.show();
        System.out.println("total: " + Account.getTotalCount());
    }
}
