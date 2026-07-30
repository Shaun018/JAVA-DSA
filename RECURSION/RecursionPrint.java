public class RecursionPrint {
    
    static void printData(int n)
    {
        if(n == 0)
        {
            return;
        }
        printData(n-1);
        System.out.println(n);
    }
    
    public static void main(String[] args) {
        RecursionPrint.printData(10);
    }
}
