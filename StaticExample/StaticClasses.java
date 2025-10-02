package StaticExample;

public class StaticClasses {
    static class Test {
         String name;

        Test(String name) {
            this.name = name;
        }
    }
    
    public static void main(String[] args) {
        // StaticClasses obj = new StaticClasses();

        //StaticClasses.Test a = obj.new Test("a"); // crate a objet
        Test b = new Test("Hamid");
        System.out.println(b.name);
    }
}
