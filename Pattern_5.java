 /* 
     * This program prints the following pattern for n=5
     *          ****1
     *          ***2
     *          **3
     *          *4
     *          5
    */
import java.util.Scanner;
class Pattern_5 
{
   
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Enter the Number Of Rows :");
        int n = sc.nextInt();

        for(int h=1;h<=n;h++)
	    {
	        for(int r=1;r<=n-h+1;r++)
	        {
	            if(r==n-h+1)
	            {
	                System.out.println(h);
	            }
	            else 
	            {
	                System.out.print("*");
	            }
	            System.out.print("");
	        }
	    }
    }
}

