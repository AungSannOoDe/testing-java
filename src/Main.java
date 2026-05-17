import interfaces.Greeting;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Greeting g1=()->{
            System.out.println("Hello World");
        };
        g1.greet();
    }
}