import java.util.*;
public class firstANDlast
{
  public static void main(String []args)
  {
     Scanner sc=new Scanner(System.in);
	 System.out.println("Enter a number:");
	 int num=sc.nextInt();
	 int last=num%10;
	 int first=0;
	 
	 while(num!=0)
	 {
	   first=num%10;
	   num/=10;
	 }
	 System.out.println("First:"+first);
	 System.out.println("Last:"+last);
	 
  }
}