public class MedianSortedArraysOP {                            // OPTIMIZED APPROACH WITHOUT MERGING

    static double median(int [] arr1, int [] arr2)
    {
        int n = arr1.length;
        int m = arr2.length;

        int t = n+m;
        int i = 0;
        int j = 0;
        double cur = 0;
        double pre = 0;

        for(int z = 0; z <= (t/2); z++)
        {
            pre = cur;

            if(i<n && j<m)
            {
                if(arr1[i]<=arr2[j])
                {
                    cur = arr1[i++];
                }
                else
                {
                    cur = arr2[j++];
                }
            }
            else if(i<n)
            {
                cur = arr1[i++];
            }
            else
            {
                cur = arr2[j++];
            }
        }
        if(t%2 == 1)
        {
            return cur;
        }
        else
        {
            return (pre+cur)/2;
        }
    }
    public static void main(String[] args) {
        int [] arr1 = {1,2,3};
        int [] arr2 = {1,3,3};

        System.out.println("Median: " + median(arr1, arr2));
    }
}
