public class StringPalindrome {

    public static boolean isP(String str)
    {
        int i = 0;
        int j = str.length()-1;

        while(i<j)
        {
            char cl = str.charAt(i);
            char cr = str.charAt(j);

            if(cl != cr)
            {
                return false;
            }

            i++;
            j--;
        }
        return true;
    }


    public static void main(String[] args) {
        String str = "madam";
        // String rev = "";

        // for(int i = 0; i < str.length(); i++)
        // {
        //     rev = str.charAt(i) + rev;
        // }

        // if(str.equals(rev))
        // {
        //     System.out.println(str  +" is a palindrome");
        // }
        // else
        // {
        //     System.out.println(str  +" is not a palindrome");
        // }

        if(isP(str))
        {
            System.out.println(str  +" is a palindrome");
        }
        else
        {
            System.out.println(str  +" is not a palindrome");
        }
    }
}
