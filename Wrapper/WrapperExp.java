package Wrapper;


class A {
    final int num = 10;
    String name;

    A(String name) {
        this.name = name;
    }

    @Override
    protected void finalize() throws Throwable {
        // TODO Auto-generated method stub
        System.out.println("object is destroyed!!");
    }
}

public class WrapperExp {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        // Integer a = 10;
        // Integer b = 20;

        swap(a, b);
        System.out.println(a + " and " + b);

        final A person1 = new A("Milon");
        person1.name = "khan Saheb";
        person1.name = "   __";
        // person1 = new A("default");
        // person1 = new A("default 2");
        System.out.println(person1.name);

        // A obj;
        // for (int i = 0; i < 1000000000; i++) {
        //     obj = new A("Know more");
        // }


    }

    static void swap(int a, int b) {
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a = " + a + " and " + "b = " + b);
    }

    // static void swap(Integer a, Integer b) {
    //     Integer temp = a;
    //     a = b;
    //     b = temp;
    //     System.out.println("a = " + a + " and " + "b = " + b);
    // }
}
