import java.util.*;
public class RemoveConsMatchingPairCharST {
    public static void main(String[] args) {
        String str = "abbacd";

        Stack<Character> s = new Stack<>();

        for (int i = 0; i < str.length(); i++) {

            char ch = str.charAt(i);
            if(!s.isEmpty() && s.peek() == ch)
            {
                s.pop();
            }
            else
            {
                s.push(ch);
            }

        }
        String r = "";

        for (int i = 0; i <= s.size(); i++) {
            r = s.pop() + r;
        }

        System.out.println("Modified String: "+ r);
    }
}
