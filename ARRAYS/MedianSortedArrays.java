public class MedianSortedArrays {

    static double median(int [] arr1, int [] arr2)
    {
        int [] result = new int [arr1.length + arr2.length];
        int i = 0;
        int j = 0;
        int k = 0;

        while(i<arr1.length && j<arr2.length)
        {
            if(arr1[i]<=arr2[j])
            {
                result[k++] = arr1[i++];
            }
            else
            {
                result[k++] = arr2[j++];
            }
        }
        while(i<arr1.length)
        {
            result[k++] = arr1[i++];
        }
        while(j<arr2.length)
        {
            result[k++] = arr2[j++];
        }

        int n = result.length;

        if(n % 2 == 0)
        {
            return (result[n/2 - 1] + result[n/2]) / 2.0;
        }
        else
        {
            return result[n/2];
        }
    }

    public static void main(String[] args) {
        int [] arr1 = {1,2,3};
        int [] arr2 = {1,3,3};

        System.out.print("Median: " + median(arr1, arr2));

    }
}
