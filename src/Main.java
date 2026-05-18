import classes.MathOperation;
import interfaces.Calulator;
import interfaces.Greeting;

import java.util.Scanner;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        Calulator  c1= MathOperation::calculate;
        System.out.println(c1.calculate(10,20));
    }
}