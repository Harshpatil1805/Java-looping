import java.util.*;
public class perfect
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int i=1;
	int sum=0;
	
	while(i<num)
	{
	  if(num%i==0)
	  {
	    sum +=i;
	  }
	  i++;
	}
	if(sum==num)
	{
	  System.out.println("It is a perfect number:"+num);
	}
	else 
	{
	  System.out.println("It is not a perfect number:"+num);
	}
  }
}