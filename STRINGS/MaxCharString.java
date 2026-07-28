import java.util.Arrays;
public class MaxCharString {
    public static void main(String[] args) {
        String s = "Hello World to Java Programming";
        String [] str = s.split(" ");

        String maxStr = str[0];
        String maxStr2 = str[0];
        
        System.out.println(Arrays.toString(str));

        int max = str[0].length();
        int max2 = str[0].length();

        for(int i = 1; i < str.length; i++)
        {
            if(str[i].length() > max)
            {
                max2 = max;
                max = str[i].length();
                maxStr2 = maxStr;
                maxStr = str[i];
            }
            else if(str[i].length() > max2)
            {
                max2 = str[i].length();
                maxStr2 = str[i];
            }
        }
        System.out.println("Maximum length of a word: " + max);
        System.out.println("Second Maximum length of a word: " + max2);
        System.out.println("Maximum word: " + maxStr);
        System.out.println("Second Maximum word: " + maxStr2);

    }
}
