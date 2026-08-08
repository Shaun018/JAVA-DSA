import java.util.*;

public class NextGreaterElementEachOP {
    public static void main(String[] args) {
        int [] arr = {1,1,2,1};

        ArrayList<Integer> al = new ArrayList<>();          // OPTIMIZED APPROACH USING STACK AND ARRAYLIST

        for (int i = 0; i < arr.length; i++) {
            al.add(-1);
        }

        // System.out.println(al);

        Stack<Integer> s = new Stack<>();

        for (int i = arr.length-1; i >= 0; i--) {
            if(!s.isEmpty() && s.peek()<=arr[i])
            {
                s.pop();
            }

            if(!s.isEmpty())
            {
                
                al.set(i, s.peek());
            }

            s.push(arr[i]);
        }

        System.out.println("Greater ELement for each element: "+al);
    }   
}
