 /* 
     Pattern 5
     OUTPUT :
     ****1
     ***2
     **3
     *4
     5

*/
import java.util.Scanner;
class Pattern_5 
{
   
    public static void main(String args[])
    {
        Scanner sc = new Scanner (System.in);
        
        System.out.print("Enter the Number Of Rows :");
        int n = sc.nextInt();

        for(int i=1;i<=n;i++)
	    {
	        for(int j=1;j<=n-i+1;j++)
	        {
	            if(j==n-i+1)
	            {
	                System.out.println(i + " ");
	            }
	            else 
	            {
	                System.out.print("* ");
	            }
	            System.out.print("");
	        }
	    }
    }
}

