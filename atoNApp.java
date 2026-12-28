import java.util.*;
public class atoNApp
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int count=1;
	
	while(count<=num)
	{
	  System.out.printf("%d\t",count);
	  count++;
	}
  }
}