
public class RemoveVowels {
    public static void main(String[] args) {
        String s = "Hello World";

        s = s.replaceAll("[aeiouAEIOU]","");
        
        System.out.println(s);

        // String str = "Hello Java";

        // char [] arr = str.toLowerCase().toCharArray();           // Character Array Approach

        // int j = 0;
        
        // for (int i = 0; i < arr.length; i++) {
        //     char ch = arr[i];
        //     if("aeiouAEIOU".indexOf(ch) == -1)
        //     {
        //         arr[j++] = arr[i];
        //     }
        // }

        // System.out.println(new String(arr, 0, j));
    }
}
