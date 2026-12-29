import java.util.*;
public class palemdrom
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int i=0;
	int r=0;
	int f=num;
	
	while(num>0)
	{
	  r=num%10;
	  i=i*10+r;
	  num=num/10;
	}
	
	if (i==f)
	{
	   System.out.println("It is a palemdrom value");
	}
	else 
	{
	   System.out.println("It is not a palemdrom value");
	}
  }
}