import java.util.*;

public class ReversePolishNotationStack {
    public static void main(String[] args) {
        String [] arr = {"2","3","+","3","*"};              // PostFix Evaluation

        Stack<Integer> s = new Stack<>();

        for (int i = 0; i < arr.length; i++) {
            String ch = arr[i]; 
            if(ch.equals("+")||ch.equals("-")||ch.equals("*")||ch.equals("/"))
            {
                int b = s.pop();
                int a = s.pop();

                if(ch == "+")
                {
                    s.push(a+b);
                }
                else if(ch == "-")
                {
                    s.push(a-b);
                }
                else if(ch == "*")
                {
                    s.push(a*b);
                }
                else if(ch == "/")
                {
                    s.push(a/b);
                }
                
            }
            else
            {
                s.push(Integer.parseInt(ch));

            }
        }

        System.out.println(s);
    }
}
