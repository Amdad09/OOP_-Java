package MyObject;
class Person {
    String name;
    int age;
    boolean isMarried;

    // constructor 
    Person(String name, int age, boolean isMarried) {
        this.name = name;
        this.age = age;
        this.isMarried = isMarried;
    }

    void newName(String name) {
        this.name = name;
    }

    void greeting() {
        System.out.println("My name is "+ name);
    }

    // Person() {
    //     name = "Siam Ahmed";
    //     age = 34;
    //     isMarried = true;
    // }

    Person() {
        this("Deafult Person", 67, true);
    }

    Person(Person other) {
        this.name = other.name;
        this.age = other.age;
        this.isMarried = other.isMarried;
    }
}

public class Index {
    public static void main(String[] args) {

        Person rahi = new Person("Rahi", 23, false);

        Person random = new Person(rahi);
        System.out.println(random.name);

        Person random2 = new Person();
        System.out.println(random2.name);

        random2.newName("Hadi");
        random2.greeting();

    }
}
