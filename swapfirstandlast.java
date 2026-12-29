import java.util.*;
public class swapfirstandlast
{
  public static void main(String []args)
  { 
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int i=num;
	int first=0;
	int last=num%10;
	int count=0;
	
	while(num!=0)
	{
	  first=num%10;
	  num/=10;
	  count++;
	}
	int power=(int)Math.pow(10,count-1);
	int middle=(i/10)%(int)Math.pow(10,count-2);
	
	int result=last * (int) Math.pow(10,count-1)+middle * 10 + first;
	
	System.out.println(+result);
	
  }
}