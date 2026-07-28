import java.util.Arrays;

public class BinarySearch {
    public static void main(String[] args) {
        int [] arr = {1,3,6,40,18,9,90,50};
        Arrays.sort(arr);     // BINARY SEARCH WORKS ON SORTED ARRAYS

        System.out.println("Sorted Array: " + Arrays.toString(arr));

        int n = 40;

        int l = 0;
        int r = arr.length - 1;

        while(l < r)
        {
            int mid = (l + r)/2;

            if(arr[mid] == n)
            {
                System.out.println("Element found at index: " + mid);
                return;
            }
            else if(arr[mid] < n)
            {
                l = mid + 1;
            }
            else
            {
                r = mid - 1;
            }
        }
        System.out.println("Element not found");
    }
}
