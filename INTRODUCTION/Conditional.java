public class Conditional {
    public static void main(String[] args) {
        
        int num = 18;

        if(num>=18){
            System.out.println("Eligible to vote");

        }
        else{
            System.out.println("Not Eligible");
        }

        int a = 12;
        int b = 4;

        if(a>b){
            System.out.println(a + " is Greater");

        }
        else if (b>a){
            System.out.println(b + " is Greater");
        }

        if(num>0){
            System.out.println("Positive");
        }
        else if (num<0){
            System.out.println("Negative");

        }
        else{
            System.out.println("Zero");
        }

        

    }
}    

