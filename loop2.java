import java.util.*;
public class loop2
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int num=sc.nextInt();
	int i=1;
	int t=0;
	
	while(i<=10)
	{
	  System.out.printf("%d + %d : ",t,num);
	  t=t+num;
	  System.out.printf("%d\n",t); 
	  i++;
	}
  }
}