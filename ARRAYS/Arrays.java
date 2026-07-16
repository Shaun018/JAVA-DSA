
public class Arrays {
    public static void main(String[] args) {
        
        int [] arr = {1,2,3,4,54,8,36,7,8};

        int sum = 0;
        for(int i = 0; i< arr.length; i++)
        {
            sum += arr[i];
            System.out.println(arr[i]);
        }

        System.out.println("Sum: "+ sum);

        for(int i:arr){ //FOR EACH LOOP
            System.out.println(i);

        }
        System.out.println("SIZE"+ arr.length);
        

        System.out.println("Even Elements");

        for(int i:arr)
        {
            if(i%2 == 0)
            {
                System.out.println(i);
            }
        }

        System.out.println("Odd Elements");

        for(int i:arr) // NORMAL for(int i = 0; i<arr.length; i++)
        {
            if(i%2 != 0)
            {
                System.out.println(i);
            }
        }

        System.out.println("Max Element:");

        int max = 0;
        int max2 = 0;
        for(int i = 0; i<arr.length;i++)
        {
            if(arr[i]>max)
            {
                max2 = max;
                max = arr[i];
            }
            else if(arr[i]>max2)
            {
                max2 = arr[i];
            }
        }

        System.out.println("Max: "+max);
        System.out.println("Second max: "+max2);


        System.out.println("SORTED OR NOT CODE:");

        int [] arr1 = {1,3,4,5,6,7,8};

        boolean r = true;
        for(int i = 0; i < arr1.length-1;i++)
        {
            if(arr1[i]>arr1[i+1])
            {
                r = false;
            }
        }
        if(r)
        {
            System.out.println("Sorted");
        }
        else{
            System.out.println("Not Sorted");
        }

    }
    
}
