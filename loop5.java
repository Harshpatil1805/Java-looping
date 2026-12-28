import java.util.*;
public class loop5
{
  public static void main(String []args)
  {
    Scanner sc = new Scanner(System.in);
	System.out.println("Enter number and its power");
    int num1=sc.nextInt();
    int num2=sc.nextInt();
    int i=1;

    while(num2!=0)
	{
	  i=i*num1;
	  num2--;
	}
     	System.out.println("Power:"+i);
  }
}