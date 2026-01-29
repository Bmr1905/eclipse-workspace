package source;
import java.util.Scanner;
import static java.lang.Math.*;
public class QuadraticEquation 
{
	public static void main(String[] Strings) 
	{ 
		Scanner input =new Scanner(System.in);
		System.out.print("Enter the value ofa");
		double a =input.nextDouble();
		System.out.print("Enter the value of b");
		double b =input.nextDouble();
		System.out.print("enter the value of c");
		double c= input.nextDouble();
		if((a==0)&& (b==0))
		{ System.out.println("Roots cannot be determined");
		
		}
		else if (a==0)
		{ System.out.println("linear equation");
		
		}
		else
		{ 
			double d=b*b-4.0*a*c;
			if(d==0.0)
			{ 	double r1=-b/(2.0*a);
				System.out.println("The roots are real and equal"+r1);
			}
			else if(d>0.0)
			{ 
				double r1=(-b+sqrt(d))/(2.0*a);
				double r2=(-b-sqrt(d))/(2.0*a);
				System.out.println("the roots are real and distinct"+r1+"and"+r2);}
			else
			{
				System.out.println("Roots are coplex and imaginary");
			}
		}
	}

}


