public class StringReverse {
    public static void main(String[] args) {
        String str = "Hello World";
        String rev = "";

        for(int i = str.length() - 1; i >= 0; i--)
        {
            rev = rev +str.charAt(i);
        }

        System.out.println("Reversed String: "+ rev);


        // Forward For LOOP
        String str2 = "Hello Python";
        String rev2 = "";
        for(int i = 0; i < str.length(); i++)
        {
            rev2 = str2.charAt(i) + rev2;
        }
        System.out.println("Reversed String: "+ rev2);
    }
}
