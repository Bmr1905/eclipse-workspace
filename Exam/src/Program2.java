
interface Resume
{ void biodata(String N,String Q,double E,String A);

}

class Student implements Resume
{
	String Name;
	String Std;
	double Result;
	String Branch;
	public void biodata(String N,String C, double R, String B)
	{ Name=N;
	Std=C;
	Result=R;
	Branch=B;
	}
	public void print()
	{System.out.println("Name"+ Name+ "Class" + Std + "Result" + Result + "Branch" + Branch);
	}
}


class Teacher2 implements Resume 
{
	String Name;
	String Qual;
	double exp;
	String Ach;
	public void biodata (String N,String Q,double E,String A)
	{Name=N;
	Qual=Q;
	exp=E;
	Ach=A;
	}
	public void print()
	{System.out.println(" Name "+Name+" Qualification "+Qual+" Experience "+exp+" Achievement "+Ach);
	}
}
	
public class Program2
{
		public static void main(String[] args) 
		{
		Student s=new Student();
		s.biodata( "Bhuvan", "3rd sem", 96.6, "cs");
		System.out.println("Student biodata");
		s.print();
		
			Teacher2 T=new Teacher2();
			T.biodata( "Raju", "BE", 25, "Best teacher");
			System.out.println("Student biodata");
			T.print();
			
		}
}


