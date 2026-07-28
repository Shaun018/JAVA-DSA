import java.util.ArrayList;

public class StringMathArrayList {
    public static void main(String[] args) {
        
        String s = "22*3+2";
        ArrayList<Integer> dg = new ArrayList<>();
        ArrayList<Character> op = new ArrayList<>();

        int num = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            if(ch == ' ')
            {
                continue;
            }
            else if(Character.isDigit(ch))
            {
                num = num*10 + (ch - '0');            // TO STORE MULTIPLE DIGIT NUMBERS
            }
            else
            {
                dg.add(num);
                op.add(ch); 
                num = 0;  
            }
        }
        dg.add(num);
        System.out.println(dg);
        System.out.println(op);


        for (int x = 0; x < op.size();) 
        {
            char ch = op.get(x);

            if(ch == '*' || ch == '/')
            {
                int val1 = dg.get(x);
                int val2 = dg.get(x+1);

                int res = (ch == '*') ? val1*val2 : val1/val2;

                dg.set(x, res);
                dg.remove(x+1);
                op.remove(x);
            }
            else{
                x++;
            }
        }

        for (int x = 0; x < op.size(); x++) 
        {
            char ch = op.get(x);

            if(ch == '+' || ch == '-')
            {
                int val1 = dg.get(x);
                int val2 = dg.get(x+1);

                int res = (ch == '+') ? val1+val2 : val1-val2;

                dg.set(x, res);
                dg.remove(x+1);
                op.remove(x);
            }
        }

        System.out.println(dg);

    }
}
