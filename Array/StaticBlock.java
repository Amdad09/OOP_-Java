package Array;

public class StaticBlock {
    static int a = 5;
    static int b;

    static {
        System.out.println("I am in static blcok");
        b = a * 3;
    }

    public static void main(String[] args) {
        StaticBlock obj = new StaticBlock(); // run only one time
        System.out.println(StaticBlock.a +" "+ StaticBlock.b);
        System.out.println(StaticBlock.a + " " + StaticBlock.b);
        
        StaticBlock.b += 3;
        System.out.println(StaticBlock.a + " " + StaticBlock.b);
        StaticBlock obj2 = new StaticBlock();
        StaticBlock.b += 3;

        System.out.println(StaticBlock.a + " " + StaticBlock.b);

    }
}
