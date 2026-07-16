import java.util.Arrays;

public class PreSufMul {
    public static void main(String[] args) 
    {
        // OPTIMIZED APPROACH

        int [] arr = {1,2,3,4};
        int [] result = new int[arr.length]; 

        result[0] = 1;

        for(int i = 1; i< arr.length; i++)
        {
            result[i] = result[i-1] * arr[i-1];
        }

        System.out.println("Prefix Array: " + Arrays.toString(result));

        int suf = 1;

        for(int i = arr.length - 1; i>=0; i--)
        {
            result[i] = result[i] *suf;
            suf = suf * arr[i];
        }

        System.out.println("Prefix Suffix Multiplication Result: " + Arrays.toString(result));
    

        // DIVISION APPROACH
        // int [] arr = {1,2,3,4};
        // int [] arr2 = arr.clone();

        // int ps = 1;
        // int ps2 = 1;
        // for(int i = 0; i<arr.length; i++)
        // {
        //     arr[i] = ps * arr[i];
        //     ps = arr[i];
        // }
        // System.out.println(ps);

        // for(int j = 0; j<arr2.length; j++)
        // {
        //     ps2 = ps;
        //     arr2[j] = ps2/arr2[j];
        // }

        // System.out.println("Multiplication Array:");
        // for(int x:arr2)
        // {
        //     System.out.print(x+" ");
        // }




        //BRUTE FORCE APPROACH
        // int [] arr3 = {1,2,3,4};
        // int [] ans = new int[arr3.length];

        // for(int i = 0; i<arr3.length; i++)
        // {
        //     int mul = 1;
        //     for(int j = 0; j<arr3.length; j++)
        //     {
        //         if(i != j)
        //         {
        //             mul = mul * arr3[j];
        //         }
        //     }
        //     ans[i] = mul;
        // }

        // System.out.println("Brute Force Result:");
        // for(int x:ans)
        // {
        //     System.out.print(x+" ");
        // }

    }
    
}
