import java.util.*;
public class loop1
{
  public static void main(String []args)
  {
    Scanner sc=new Scanner(System.in);
	System.out.println("What table u want to know:");
	int num=sc.nextInt();
	int i=1;
	int total=0;
	
	while(i<=10)
	{
	  total=num*i;
	  System.out.printf("%d x %d : %d\n",num,i,total);
	  i++;
	}
    
  }
}