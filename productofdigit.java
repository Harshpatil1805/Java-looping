import java.util.*;
public class productofdigit
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int i=1;
	int j=0;
	
	while(num>0)
	{
	   j=num%10;
	   i=i*j;
	   num/=10;
	}
	System.out.println(+i);
  }
}