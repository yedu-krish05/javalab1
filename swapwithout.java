public class swap
{
	public static void main(String[]args)
	{
		int a=10;
		int b=90;
		int temp=0;
		System.out.println("before");
		System.out.println("a="+a +"b="+b);
		System.out.println("after");
		temp=a;
		a=b;
		b=temp;
		System.out.println("a="+a +"b="+b);
	}
}