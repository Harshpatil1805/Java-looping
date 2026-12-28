import java.util.*;
public class loop4
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int t=1;
	
	while(num!=0)
	{
	  t=t*num;
	  num--;
	}
	System.out.println("Total:"+t);
	
  }
}