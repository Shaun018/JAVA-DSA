public class TwoDimensionalArray {
    public static void main(String[] args) {
        int [][] arr = {{1,2,3},{4,5,6},{7,8,9}};

        int sum = 0;
        for(int i = 0; i < arr.length; i++)
        {
            for (int j = 0; j < arr[i].length; j++)
            {
                System.out.print(arr[i][j]+" ");
                sum += arr[i][j];
            }
            System.out.println(); // Move to the next line after printing each row
        }
        System.out.println("Sum of all elements: " + sum);


        //Displaying Left Diagonal
        System.out.println("Left Diaghonal:");

        for(int i = 0; i<arr.length; i++)
        {
            for(int j = 0; j < arr[i].length; j++)
            {
                if(i == j)
                {
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }

        //Display Right Diagonal

        System.out.println("Right Diagonal:");
        for(int i = 0; i < arr.length; i++)
        {
            System.out.println(arr[i][arr.length - i - 1]);
        }

    }
}
