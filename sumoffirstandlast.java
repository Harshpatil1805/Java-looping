import java.util.*;
public class sumoffirstandlast
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enetr a number");
	int num=sc.nextInt();
	int first=0;
	int last=num%10;
	
	while(num!=0)
	{
	  first=num%10;
	  num/=10;
	}
	System.out.printf("First:%d + Last:%d = %d",first,last,(first+last));
  }
}