import java.util.*;
public class prime
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int i=1;
	int count=0;
	
	while(i<=num)
	{
	  if(num%i==0)
	  {
	     count++;
	  }
	  i++;
	}
	if(count==2)
	{
	  System.out.println("It is a prime number:"+num);
	}
	else
	{
	  System.out.println("It is not a prime number:"+num);
	}
  }
}