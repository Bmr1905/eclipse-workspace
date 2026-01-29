package lab;
import java.util.Scanner;

public class Student 
{
	String USN, Name, Branch, Phone;
	Scanner input = new Scanner(System.in);
	
	void read()
	{
		
		System.out.println("Enter Student Details: ");
		System.out.println("Enter USN");
		USN = input.nextLine();
		
		System.out.println("Enter Name");
		Name = input.nextLine();
		
		System.out.println("Enter Branch");
		Branch = input.nextLine();
		
		System.out.println("Enter Phone");
		Phone = input.nextLine();
		
	}
	
	void display()
	{
		System.out.printf("%s \t %s \t %s \t %s", USN, Name, Branch, Phone);
	}

	
	public static void main(String[] args) 
	{
		
		Scanner input = new Scanner(System.in);
		System.out.println("Enter number of student records: ");
		int number = input.nextInt();
		
		Student s[] = new Student[number];
		
		//Read Student details into array of student objects
		for(int i=0; i<number; i++)
		{
			s[i] = new Student();
			s[i].read();
		}
		
		//Display student information
		System.out.println("USN\t Name\t Branch\t Phone");
		for(int i=0; i<number; i++)
		{
			System.out.println();
			s[i].display();
		}
	}
}


