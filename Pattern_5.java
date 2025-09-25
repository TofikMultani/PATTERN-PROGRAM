import java.util.Scanner;
class Pattern_5 
{
    /* This is a comment 
     * This program prints the following pattern for n=5
     * ****1
     * ***2
     * **3
     * *4
     * 5
    */
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Enter the Number Of Rows :");
        int n = sc.nextInt();

        for(int i=1;i<=n;i++)
        {
            for(int j=n;j>=1;j--)
            {
                if(j>i)
                {
                    System.out.print("*");
                }
                else
                {
                    System.out.print(i);
                }
            }   
            System.out.println();
        }
    }
}
