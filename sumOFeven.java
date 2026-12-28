import java.util.*;
public class sumOFeven
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int i=2;
	int sum=0;
	
	while(i<=num)
	{
	  sum=sum+i;
	  i+=2;
	}
	System.out.println(+sum);
  }
}