import interfaces.Greeting;

import java.util.function.Predicate;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Predicate<Integer> p1=( num)->num%2==0;
        p1.test(10);
        System.out.println(p1.test(3));

    }
}