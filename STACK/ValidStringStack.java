import java.util.*;

public class ValidStringStack {
    public boolean isValid(String s) {

        HashMap<Character, Character> map = new HashMap<>();

        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');

        Stack<Character> stack = new Stack<>();

        for (char ch : s.toCharArray()) 
        {
            if (map.containsValue(ch)) 
            {
                stack.push(ch);
            }

            else if (map.containsKey(ch)) 
            {
                if (stack.isEmpty() || stack.pop() != map.get(ch)) 
                {
                    return false;
                }
            }
            
        }

        return stack.isEmpty();
    }

    public static void main(String[] args) {
        ValidStringStack vp = new ValidStringStack();

        System.out.println(vp.isValid("()"));      // true
        System.out.println(vp.isValid("()[]{}"));  // true
        System.out.println(vp.isValid("(][)"));    // false
        System.out.println(vp.isValid("([)]"));    // false
        System.out.println(vp.isValid("{[]}"));    // true
    }
}