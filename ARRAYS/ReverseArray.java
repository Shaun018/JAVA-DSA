public class ReverseArray {
    public static void main(String[] args) {
        
        System.out.println("Reversing the Array Code:");

        int[] arr1 = {1,2,3,4,5,6,7,8,9};
        System.out.println("Original ARRAY:");          // OR CONVERT ARRAY TO STRING  Sopln(Arrays.toString(arr1))
        for(int i:arr1)
        {
            System.out.print(i+" ");
        }

        int i = 0;
        int j = arr1.length-1;
        int t = 0;

        while(i<j)                 // TWO POINT STRATEGY
        {
            t = arr1[i];              
            arr1[i] = arr1[j];
            arr1[j] = t;
            i++;
            j--;
        }

        System.out.println("\nReversed ARRAY:");
        for(int k:arr1)
        {
            System.out.print(k+" ");
        }
    }
    
}
