public class PrefixSum {
    public static void main(String[] args) {
        int [] arr = {1,2,3,4,5,6,7};

        int ps = 0;
        for(int i = 0; i<arr.length; i++)
        {
            arr[i] = ps + arr[i];
            ps = arr[i];
        }
        System.out.println("Prefix Sum Array:");
        for(int x:arr)
        {
            System.out.print(x+" ");
        }
    }
}
