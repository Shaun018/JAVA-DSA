public class AddandSwap {
    public static void main(String[] args){

        int a = 100;  // Stored in StackED Memory
        int b = 200;  // After usage removed from the memory

        System.out.println(a);
        System.out.println(b);


        int num = 1234;
        int l = num%10;
        int s = num/1000;
        System.out.println(s+l);


        System.out.println("Swapping with an extra variable:");
        int temp = a;
        a = b;
        b = temp;
        System.out.println(a);
        System.out.println(b);

        System.out.println("Swapping without an extra variable:");

        a = a+b;
        b = a-b;
        a = a-b;

        System.out.println(a);
        System.out.println(b);


        System.out.println("Swapping with XOR ^:");

        a = a^b;
        b = a^b;
        a = a^b;

        System.out.println(a);
        System.out.println(b);
    }
    
}
