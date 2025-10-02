package Array;

class Human {
    static int population; //static value
    static String planet = "Earth"; 

    String name;
    int age;
    int salary;
    boolean isMarried;

    Human(String name, int age, int salary, boolean isMarried) {
        this.name = name;
        this.age = age;
        this.salary = salary;
        this.isMarried = isMarried;
        population++;
    }

    Human() {
        
    }
    void greeting() {
        System.out.println("Hey! This is :" + this.name);
        System.out.println("I am " + age);
    }
    
    static void populationCount() {
        System.out.println("Now populations are: " + Human.population + " and live in " + Human.planet);
        // System.out.println(this.age);
    }
     
}

