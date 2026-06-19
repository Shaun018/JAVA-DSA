public class Loops {
    public static void main(String[] args) {
        for(int i = 1; i<=10; i++)
        {
            System.out.println(i);
        }

        int n = 10;
        int sum = 0;

        for(int i = 0; i<= n; i++)
        {

            sum += i;
        }

        System.out.println(sum); // formula =  n*(n+1)/2

        int l = 40;

        for(int i = 1; i<= l; i++) 
        {
            if(i%2 == 0)
            {
                System.out.println(i);
            }
        }

        int i =1;

        while(i<=n)
        {
            if(i%2 == 0)
            {
                System.out.println(i);
            }
            i++;
        }

        while(l>=1)
        {
            if(l%2 == 0)
            {
                System.out.println(l);
            }
            l--;
        }

        int num1 = 439;
        int d = num1;
        int s = 0;
        int p = 1;

        int lt = 0;
        while(d>0)
        {
            lt = d%10;
            s += lt;
            p *= lt;
            d = d/10;
        }
        System.out.println("SUM: "+ s);
        System.out.println("PRODUCT: "+ p);
    
    }
    
}
