public class asciii
{
  public static void main(String []args)
  {
	int ascii= 0;
	char ch= (char) ascii;
	
	while(ascii<=127)
	{
	   System.out.printf("%c = %d\n",ch,ascii);
	   ch++;
	   ascii++;
	}
  }
}