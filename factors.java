import java.util.*;
public class factors
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number:");
	int fact=sc.nextInt();
	int i=1;
	while(i<=fact)
	{ 
	   int sum=fact%i;
	   if(sum==0)
	   {
	      System.out.println(+i);
	   }
	  i++;
	}
  }
}