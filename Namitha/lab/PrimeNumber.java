package lab;

import java.util.Scanner;

public class PrimeNumber 
{
	  public static void main(String[] args)
	  {

	    Scanner input = new Scanner(System.in);
	    System.out.println("Enter the number ");
		int num = input.nextInt();
	    boolean flag = false;
	    if(num==0 || num==1)
	    {	
	    	System.out.println(num + " is not a prime number");
	    }
	    else
	    {
		    for (int i = 2; i <= num/2; ++i) 
		    {
		      if (num % i == 0) {
		        flag = true;
		        break;
		      }
		    }
	
		    if (!flag)
		      System.out.println(num + " is a prime number");
		    else
		      System.out.println(num + " is not a prime number");
		  }
	  }
}

	
	
	
	

