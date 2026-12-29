import java.util.*;
public class baseandpower
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter base and its power:");
	int base=sc.nextInt();
	int power=sc.nextInt();
	int i=1;
	while(power!=0)
	{
	   i=i*base;
	   power--;
	}
	System.out.println(+i);
  }
}