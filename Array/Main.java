package Array;

public class Main {
    public static void main(String[] args) {
        Human human1 = new Human("Hamid", 37, 34000, true); //instance of a Human class
        Human human2 = new Human("Rasid", 23, 20000, true);

        human1.greeting();
        human2.greeting();
        Human.populationCount();

        System.out.println(Human.population);

        // Human h1 = new Human();
        Main call = new Main(); // instance of a Main class

        call.call();
        fun();
    }

    public void call() {
        fun();
        System.out.println("hei! come in");
    }

    static void fun() {
        Main obj = new Main();
        obj.call();
        System.out.println("Fun");
    }
}
