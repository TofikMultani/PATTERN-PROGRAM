/* Pattern 8
    OUTPUT :
    *****
    0****
    01***
    012**
    0123*
*/

import java.util.Scanner;
class Pattern_8 
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter The Number Of Rows :");
        int n = sc.nextInt();

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<i;j++)
            {
                System.out.print(j+" ");
            }
            for(int k=0;k<=4-i;k++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
