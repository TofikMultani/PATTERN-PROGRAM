/* Pattern 10
    OUTPUT :
         0
        01
       012
      0123
     01234
*/

import java.util.Scanner;
class Pattern_10 {
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter The Number Of Rows :");
        int n = sc.nextInt();

        for(int i=0;i<n;i++)
        {
            for(int j=0;j<n-i-1;j++)
            {
                System.out.print(" ");
            }
            for(int k=0;k<=i;k++)
            {
                System.out.print(k);
            }
            System.out.println();
        }
    }
}
