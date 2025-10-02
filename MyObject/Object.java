package MyObject;
class Teacher {
    String name;
    String subject;
    int experience;

// one 
    Teacher(String name, String subject, int experience) {
        this.name = name;
        this.subject = subject;
        this.experience = experience;
    }

// two 
    Teacher() {
        this("Default Teacher", "Default Subject", 12);
    }
// three 
    // Teacher() {

    // }

// four 
    Teacher(Teacher other) {
        this.name = other.name;
        this.subject = other.subject;
        this.experience = other.experience;
    }
}


public class Object {
    public static void main(String[] args) {
        Teacher akram = new Teacher("Akram", "Mathematics", 25);
        // Teacher parvez = new Teacher();
        // parvez = akram;

        Teacher parvez = new Teacher(akram);
        System.out.println(parvez.experience);
    }
}
