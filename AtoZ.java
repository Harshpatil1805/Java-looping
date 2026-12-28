public class AtoZ
{
  public static void main(String []args)
  {
    char ch='a';
	int num = (int)ch;
	while(num<=122)
	{ 
      ch = (char)num;
	  System.out.println(ch);
	  num++;
	}
  }
}