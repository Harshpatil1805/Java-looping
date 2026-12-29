import java.util.*;
public class duck
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int i=num;
	int count=0;
	int check=0;
	
	while(num!=0)
	{ 
	  check=num%10;
	  if(check==0)
	  {
	    count++;
	  }
	  num/=10;
	}
	if(count>=1)
	{
	  System.out.println("Duck value:"+i);
	}
	else
	{
	  System.out.println("Not a duck valu:"+i);
	}
  }
}