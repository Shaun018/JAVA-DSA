import java.util.Arrays;
 public class NextGreaterElementEach {
    public static void main(String[] args) {
        
        int [] arr = {1,1,2,1};

        int [] gee = new int[arr.length];                               // BRUTE FORCE APPROACH

        for (int i = 0; i < gee.length; i++) {
            gee[i] = -1;
        }


        for (int i = 0; i < arr.length-1; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if(arr[i]<arr[j])
                {
                    gee[i] = arr[j];
                    break;
                }
            }
        }

        System.out.println("Greater ELement for each element: "+Arrays.toString(gee));
    }
}
