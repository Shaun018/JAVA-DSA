public class PatternProblems {
    public static void main(String[] args) {
        
        System.out.println("PATTERN 1111 2222...:");

        for(int i = 1; i< 6; i++)
        {
            for(int j = 1; j<5; j++)
            {
                System.out.print(i);
            }
            System.out.println();
        }


        System.out.println("PATTERN 54321 54321....:");
        for(int i = 1; i< 5; i++)
        {
            for(int j = 5; j>0; j--)
            {
                System.out.print(j);
            }
            System.out.println();
        }

        System.out.println("PATTERN HOLLOW SQUARE");

        for(int i = 1; i<6;i++)
        {
            for(int j = 1; j<6; j++)
            {
                if(i == 1||i == 5||j == 1||j == 5)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        System.out.println("PATTERN number triangle");

        for(int i = 1; i<6;i++)
        {
            for(int j = 1; j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }


        System.out.println("PATTERN desc number triangle");

        for(int i = 5; i>=1;i--)
        {
            for(int j = 5; j>=i;j--)
            {
                System.out.print(j);
            }
            System.out.println();
        }


        System.out.println("PATTERN ascen number down triangle");

        for(int i = 5; i>=1;i--)
        {
            for(int j = 1; j<=i;j++)
            {
                System.out.print(j);
            }
            System.out.println();
        }


        System.out.println("PATTERN SPACE NUMBER UP TRIANGLE");
        for(int i = 1; i<=5;i++)
        {
            for(int s = i; s<5;s++)
            {
                System.out.print(" ");
            }
            for(int j = 1; j<=i; j++)
            {
                System.out.print(j);
            }
            System.out.println();

        }


        System.out.println("PATTERN Z");

        for(int i = 1; i<8;i++)
        {
            for(int j = 1; j<8; j++)
            {
                if(j == 4||(i == 1 && j < 4)||(i == 7 && j>4))
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        System.out.println("PATTERN chakra");

        for(int i = 1; i<8;i++)
        {
            for(int j = 1; j<8; j++)
            {
                if(j == 4||(i == 1 && j < 4)||(i == 7 && j>4)||(i>3 && j ==1)||i == 4||(i<4 && j == 7))
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }

        System.out.println("PATTERN pyramid EQUILATERAL TRIANGLE");

        for(int i = 1; i<6; i++)
        {
            for(int s = 4; s>=i;s--)
            {
                System.out.print(" ");
            }
            for(int j =1; j <= 2*i-1;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("PATTERN inverted pyramid EQUILATERAL TRIANGLE");

        for(int i = 5; i>0; i--)
        {
            for(int s = 4; s>=i;s--)
            {
                System.out.print(" ");
            }
            for(int j = 2*i-1; j >= 1;j--)
            {
                System.out.print("*");
            }
            System.out.println();
        }


        System.out.println("PATTERN  COMPLETE DIAMOND");

        for(int i = 1; i<6; i++)
        {
            for(int s = 4; s>=i;s--)
            {
                System.out.print(" ");
            }
            for(int j =1; j <= 2*i-1;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
        for(int i = 4; i>0; i--)
        {
            for(int s = 4; s>=i;s--)
            {
                System.out.print(" ");
            }
            for(int j = 2*i-1; j >= 1;j--)
            {
                System.out.print("*");
            }
            System.out.println();
        }


        System.out.println("Inverted triangle star:");
        for(int i = 5; i>0;i--)
        {
            for(int j = 1; j<=i; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        System.out.println("Floyd Triangle");
        int n = 1;

        for(int i = 1; i<6;i++)
        {
            for(int j = 1; j<=i; j++)
            {
                System.out.print(n);
                if(j < i)
                {
                    System.out.print("*");
                }
                n++;
            }
            System.out.println();
        }

        System.out.println("Alphabet Triangle:");

        int ch = 64;

        for(int i = 1; i<6;i++)
        {
            for(int j = 1; j<=i; j++)
            {
                System.out.print((char)(ch+j));
            }
            System.out.println();
        }

        System.out.println("Diamond");

        for(int i = 1; i<5;i++)
        {
            for(int s = 3; s>=i; s--)
            {
                System.out.print(" ");

            }
            for(int j = 1; j <= (2*i)-1 ;j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }

        for(int i = 3; i >= 1; i--)
        {
            for(int s = 1; s<= 4-i; s++)
            {
                System.out.print(" ");
            }
            for(int j = 1; j <= 2*i - 1; j++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
