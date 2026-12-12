package day4;

import java.util.HashSet;
import java.util.ArrayList;

public class Main {
    public static void main (String[] args){
        ArrayList<Account> all = new ArrayList<>();

        Account kim = new Account("Kim");
        all.add(kim);
        Account lee = new VipAccount("Lee", 0, 10);
        all.add(lee);
        Account park = new TrialAccount("Park");
        all.add(park);

        System.out.println("== event 1: 500");
        for (Account a : all){
            giveEvent(a, 500);
        }

        System.out.println("== event 2: 600");
        for (Account a : all){
            giveEvent(a, 600);
        }

        System.out.println("== vip only");
        for (Account a : all) {
            if (a instanceof VipAccount v) {
                System.out.println(v.getName() + " bonus " + v.getBonusRate());
            }
        }

        System.out.println("== equals");
        Account first = all.get(0);
        Account same = first;

        System.out.println(first == same);              // same object?
        System.out.println(first.equals(all.get(1)));   // Kim and Lee same account?

        HashSet<Account> set = new HashSet<>();
        set.add(first);
        set.add(same);
        set.add(all.get(1));
        System.out.println(set.size());                 // how many different accounts?

        System.out.println(all);                        // print whole list
    }

    static void giveEvent(Account a, int amount) {
        boolean ok = a.addPoint(amount);
        System.out.println(a + " (" + ok + ")");
    }
}
