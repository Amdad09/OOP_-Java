package MyObject;

class Students {
    int ids;
    String name;
    double marks = 93.5;

    void greeting() {
        System.out.println("Hi! my name is " + name);
    }
    
    Students(){
        name = "Masud";
        ids = 4;
        marks = 97.32;
    }
}

class Animal {
    String name;
    String color;
    boolean isAttack;

    void greeting() {
        System.out.println("Hi! my name is " + name);
    }

    void nameChange(String newName) {
        System.out.println("My old name was "+ name);
        this.name = newName;
        System.out.println("New name is : "+ name);
    }

     Animal(String name, String color, boolean isAttack) {
         this.name = name;
         this.color = color;
         this.isAttack = isAttack;
    } 
}

   

public class Main {
    public static void main(String[] args) {

        // store 5 rolls and names 
        // int[] numbers = new int[5];
        // String[] names = new String[5];

        // store 5 studentss data, name, roll no, marks 
        // int[] ids = new int[5];
        // String[] name = new String[5];
        // double[] marks = new double[5];

        // Students studentss = new Students[5];
        // System.out.println(studentss.toString());

        Students students1 = new Students();
        students1.name = "Hamid";
        students1.ids = 4;
        students1.marks = 97.3;

        students1.greeting();
        // students1.level = 3;

        Students students2 = new Students();
        System.out.println(students2.marks);

        System.out.println(students1.marks);
        System.out.println(students1.name);
        System.out.println(students1.ids);

        Animal dog = new Animal("Jarman Shepard", "Orange", true);

        System.out.println(dog.name);
        dog.nameChange("Lalu");

    }
        
    public static void someEat(){
        System.out.println("They know");
    }
    
        
}