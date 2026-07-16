public class MergeSort {                                        // RECURSION APPROACH

    static void mergesort(int [] arr, int l, int r)
    {
        if(l >= r)
        {
            return;
        }
        int mid = (l+r)/2;

        mergesort(arr, l, mid);
        mergesort(arr, mid+1, r);
        merge(arr, l, mid, r); 

    }


    static void merge(int[] arr, int l, int mid, int r)
    {
        int n = mid - l + 1;
        int m = r - mid;

        int [] leftarr = new int[n];
        int [] rightarr = new int[m];

        for(int i = 0; i< n; i++)
        {
            leftarr[i] = arr[l+i];

        }
        for(int i = 0; i < m; i++)
        {
            rightarr[i] = arr[mid+1+i];
        }

        int i = 0;
        int j = 0;
        int k = l;

        while(i<n && j<m)
        {
            if(leftarr[i] <= rightarr[j])
            {
                arr[k++] = leftarr[i++];
            }
            else
            {
                arr[k++] = rightarr[j++];
            }
        }
        while(i<n)
        {
            arr[k++] = leftarr[i++];
        }
        while(j<m)
        {
            arr[k++] = rightarr[j++];    
        }
    }

    public static void main(String[] args) 
    {
        
        int [] arr = {3,1,2,5,7,8,10,42,4};

        mergesort(arr, 0, arr.length - 1);  

        for (int i : arr) {
            System.out.print(i + " ");
        }

    }
}
