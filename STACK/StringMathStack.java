import java.util.*;

public class StringMathStack {
    public static void main(String[] args) {
        String str = "2+2";                    // USING STACK

        Stack<Integer> stack = new Stack<>();  
        char op = '+';

        int num = 0;

        for (int i = 0; i < str.length(); i++) 
        {
            char ch = (i == str.length()) ? '+' : str.charAt(i);

            if(Character.isDigit(ch))
            {
                num = num * 10 + (ch ='0');
            }
            else if (ch != ' ') 
            {
                if(op == '+')
                {
                    stack.push(num);
                }
                else if (op == '-') 
                {
                    stack.push(num);    
                }
                else if (op == '*') 
                {
                    stack.push(stack.pop() * num);    
                }
                else if (op == '/') 
                {
                    stack.push(stack.pop() / num);    
                }
                op = ch;
                num = 0;
            }
        }

        System.out.println(stack);
        int res = 0;
        for (int i = 0; i <= stack.size(); i++) {
            res = res + stack.pop();
        }

        System.out.println(res);
    }
}
