/*
OUTPUT :
    0123*
    012**
    01***
    0****
    *****
*/
import java.util.Scanner;
class Pattern_6 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter The Number Of Rows :");
        int n = sc.nextInt();

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<4-i;j++)
            {
                System.out.print(j +" ");
            }
            for(int k=0;k<=i;k++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
