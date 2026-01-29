package lab;
import java.util.Scanner;
public class ArthmeticCalulator {
public static void main(String[]args)
	{ Scanner input=new Scanner(System.in);
	System.out.println("enter the two numbers to perform operations ");
		float num1 = input.nextFloat();
		float num2 = input.nextFloat();
		System.out.println("Enter the operator");
		String op = input.next();
		float result = 0;
		
		switch(op)
		{
		case "+":
			result = num1 + num2;
			break;
		case "-":
			result = num1 - num2;
			break;
		case "*":
			result = num1 * num2;
			break;
		case "/":
			result = num1 / num2;
			break;
		case "%":
			result = num1 / num2;
			break;
		default: 
			System.out.println("Invalid operator");
			System.exit(0);
		}
		
		System.out.println("Result = " + result);
	}
}
			
			
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	