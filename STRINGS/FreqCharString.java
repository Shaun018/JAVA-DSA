import java.util.Arrays;
public class FreqCharString {
    public static void main(String[] args) {
        String s = "aabbscccsszz";

        char [] str  = s.toCharArray();
        
        System.out.println(Arrays.toString(str));
        int [] freq = new int[26];

        for(int i = 0; i < str.length; i++)
        {
            freq[str[i] - 'a']++;
        
        }
        System.out.println(Arrays.toString(freq));

        for(int i = 0; i < freq.length; i++)
        {
            if(freq[i] > 0)
            {
                System.out.println((char)(i + 'a') + " - " + freq[i]);
            }
        }

        
        // Using ASCII values
        // System.out.println("Using ASCII values");    
        // int [] freq2 = new int[256];
        // for(int i = 0; i < str.length; i++)
        // {
        //     freq2[str[i]]++;
        // }
        // for(int i = 0; i < freq2.length; i++)
        // {
        //     if(freq2[i] > 0)
        //     {
        //         System.out.println((char)(i) + " - " + freq2[i]);
        //     }
        // }
        // System.out.println(Arrays.toString(freq2));
    }
}
