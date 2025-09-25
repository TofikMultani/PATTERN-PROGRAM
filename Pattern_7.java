/* Pattern 7
    OUTPUT :

    *****
    ****0
    ***01
    **012
    *0123
*/
import java.util.Scanner;
class Pattern_7 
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
                System.out.print("* ");
            }
            for(int k=0;k<=i-1;k++)
            {
                System.out.print(k + " ");
            }
            System.out.println();
        }
    }
}
