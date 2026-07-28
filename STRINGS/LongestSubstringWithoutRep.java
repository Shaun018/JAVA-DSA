import java.util.HashSet;

public class LongestSubstringWithoutRep {
    public static void main(String[] args) {
        
        String s = "abcabcdb";
        int max = 0;

        for(int i = 0; i < s.length(); i++)
        {
            HashSet<Character> sub = new HashSet<>();   // USING HASHSET DATA STRUCTURE BRUTE FORCE
            for(int j = i; j < s.length(); j++)
            {
                char ch = s.charAt(j);
                if(sub.contains(ch))
                {
                    break;
                }
                sub.add(ch);
                max = Math.max(max, j-i+1);
            }
        }

        System.out.println("The Longest Substring Length: "+ max);
    }
}
