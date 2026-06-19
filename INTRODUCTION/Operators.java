public class Operators {
    public static void main(String[] args) {
        
        int a = 10;
        int b = 20;

        System.out.println(a+b);
        System.out.println(a-b);
        System.out.println(a*b);
        System.out.println(b/a);
        System.out.println(b%a);

        int num = 10;
        System.out.println("Number:"+ num);
        num+= 5;
        System.out.println(num);

        num/= 2;
        System.out.println(num);

        System.out.println(a<b);
        System.out.println(a>b);
        System.out.println(a<=b);


        System.out.println("Logical");

        System.out.println(true&& true);
        System.out.println(true&& false);

        System.out.println(false||true);
        System.out.println(false||false);

        System.out.println(!true);
        System.out.println(!false);

        System.out.println("Bitwise");

        System.out.println(5 & 2);
        System.out.println(5 | 2);
        System.out.println(5 ^ 2);
        System.out.println(~5);
        System.out.println(5<<1);
        System.out.println(5>>1);
    }
    
}
