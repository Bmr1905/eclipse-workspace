package lab;

interface Resume 
{
   
	 // abstract method
	 void biodata(String N, String Q, double E, String A);
 }

class Teacher implements Resume
{
   
	 String Name;
	 String Qual;
	 double Exp;
	 String Ach; 

	 public void biodata(String N, String Q, double E, String A)             
     {
	       	Name = N;
			Qual = Q;
			Exp = E;
			Ach = A;
     }
	 public void printResume() 
	 {
		 System.out.println("Name: " + Name + " Qualification: "+ Qual + " Experience: " + Exp + " Achievements " + Ach);
	 }
}

class Student1 implements Resume
{
   
	 String Name;
	 String Std;
	 double Result;
	 String Branch; 
 
	 public void biodata(String N, String C, double R, String B)             
     {
	       	Name = N;
	        Std = C;
			Result = R;
			Branch = B;
     }
	 public void printResume() {
		 	System.out.println("Name: " + Name + " Class:" + Std + "Result " + Result + " Discipline " + Branch);
	 }
}

class Program 
{
   
	public static void main (String[] args) 
	{
   
	     // creating an instance of Teacher
	     Teacher T = new Teacher();
	     T.biodata("Bhuvi", "PhD",28.6,"Best Teacher");
	     System.out.println("Teacher Biodata :");
	     T.printResume();
	       
	     // creating instance of the Student.
	     Student1 S = new Student1();
	     S.biodata("Anu","First Year", 96.6,"CSE");
	     System.out.println("Student Biodata :");
	     S.printResume(); 
	}
}
