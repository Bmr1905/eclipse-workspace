package lab;


import java.util.Scanner;
public class student 
{
		String USN1;
		String NAME1;
		String BRANCH1;
		String PHONE1;

		public student(String usn, String name, String branch, String phone)
		{
			USN1 = usn;
			NAME1 = name;
			BRANCH1 = branch;
			PHONE1 = phone;
		}
			public static void main(String[]  args) 
			{
				Scanner in = new Scanner (System.in);        
				System.out.println("Enter the total no of students: ");        
				int n = in.nextInt();        
				student S[] = new student[n];        
//				String usn, name, branch, phone;  
				
				for(int i=0;i<n;i++)        
				{        
					System.out.println("Enter details of students"+(i+1));        
					System.out.println("usn:");        
					usn = in.next();        
					System.out.println("Name:");        
					name = in.next();        
					System.out.println("Branch:");        
					branch = in.next();        
					System.out.println("Phone:");        
					phone = in.next();        
					S[i] = new student(usn, name, branch, phone);       
				}   
				
				System.out.println("Print Student details");    
				System.out.println("USN\t NAME\t BRANCH\t PHONE\t"); 
				
				for(int i=0;i<n;i++)    
				{    System.out.println(S[i].USN1+"\t"+S[i].NAME1+"\t"+S[i].BRANCH1+"\t"+S[i].PHONE1);    
				}
			}
}

