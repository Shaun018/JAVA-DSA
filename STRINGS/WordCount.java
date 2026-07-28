public class WordCount {
    public static void main(String[] args) {
        String str = "Hello World Welcome to Java Programming";
        int count = 1;

        for(int i = 0; i < str.length(); i++)
        {
            if(str.charAt(i) == ' ')
            {
                count++;
            }
        }
        System.out.println("Number of words in the string: "+ count);



        // ARRAY APPROACH
        String [] arr = str.split(" ");
        System.out.println("Number of words in the string: "+ arr.length);
    }
}
