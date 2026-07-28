public class RecognizeChar {
    public static void main(String[] args) {
        String str = "Hi123@##sk";

        int ct = 0;
        int dg = 0;
        int sp = 0;


        for(int i = 0; i < str.length();i++)
        {
            char ch = str.charAt(i);

            if(ch>='a' && ch<='z' || ch>='A' && ch<='Z')
            {
                ct++;
            }
            else if(ch>='0' && ch<='9')
            {
                dg++;
            }
            else
            {
                sp++;
            }
        }
        System.out.println("Alphabets: "+ct);
        System.out.println("Digits: "+dg);
        System.out.println("Special Characters: "+sp);
    }
}
