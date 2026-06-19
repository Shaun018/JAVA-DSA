public class Methods {                           // METHODS OR FUNCTIONS ARE STORED IN STACK MEMORY AND AFTER EXECUTION, IT BECOMES EMPTY
    
    static void m1()                            //TYPE1: Without return and without parameters
    {

        final int a = 2;
        System.out.println("Methond m1 "+ a);
        //int a = 4;                                  // Error due to final keyword
    }
    
    static void m1(int a, int b)                //TYPE2: Without return and with parameters
    {
                                               // "final." is a keyword used for not allowing method overring
        System.out.println(a/b);
    }
    
    static String vote()                        //TYPE3: With return and without parameters
    {
        int age = 23;
        
        return(age > 18) ? "Eligible" : "Not Eligible"; // Ternary operators --> condition ? true(execute) : false(execute)
    }

    static int mul(int a, int b)                //TYPE4: With return and with parameters
    {
        return(a*b);
    }

class B extends Methods
{
    static void m1(int a, int b)
    {
        System.out.println(a+b);
    }
}
    
    public static void main(String[] args) {
        
        Methods.m1();
        Methods.m1(6,9);             
        System.out.println(Methods.vote());
        System.out.println(Methods.mul(9,5));
    }
}
