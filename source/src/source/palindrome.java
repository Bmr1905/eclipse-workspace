
package source;
import java.util.Scanner;
public class palindrome 
{
	public static void main(String[] args)
	{
		Scanner in = new Scanner(System.in);
		int rem,sum=0,temp;
		System.out.println("Enter the number: ");
		int n = in.nextInt();
		temp=n;
		while(n>0)
		{
			rem=n%10;
			sum=(sum*10)+rem;
			n=n/10;
		}
		if(temp==sum)
			System.out.println("palindrome number");
		else
			System.out.println("not palindrome");
		
	}
}