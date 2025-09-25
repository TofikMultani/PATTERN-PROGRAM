
/*
    Pattern 1
    OUTPUT :
    *
    *
    *
    *
    *
*/
import java.util.Scanner;
class Pattern_1
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);

        System.out.print("Enter The Number Of Rows :");
        int n = sc.nextInt();

        for(int i=0;i<n;i++)
        {
            System.out.println("* ");
        }
    }
}