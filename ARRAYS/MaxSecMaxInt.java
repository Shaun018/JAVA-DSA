public class MaxSecMaxInt {
    public static void main(String[] args) {
        int num2 = 79436;
        int e = num2;
        int max = 0;
        int max2 = 0;

        int t = 0;

        while(e>0)
        {
            t = e%10;
            if(t>max)
            {
                max2 = max;
                max = t;
            }
            else if(t>max2)
            {
                max2 = t;
            }
            e = e/10;
        }

        System.out.println("Largest: " + max);
        System.out.println("Second Largest: "+ max2);
    }
    
}
