/*
        Pattern_2
        OUTPUT :
        1
        11
        111
        1111
        11111
 */

import java.util.Scanner;

class Pattern_2
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Enter the Number Of Rows :");
        int n= sc.nextInt();

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print("1 ");
            }
            System.out.println();
        }
    }
}
