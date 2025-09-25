/*
    Pattern 9
    OUTPUT :
      01234
      0123
      012
      01
      0
 */

import java.util.Scanner;

class Pattern_9 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter The Number Of Rows :");
        int n = sc.nextInt();

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i;j++)
            {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
