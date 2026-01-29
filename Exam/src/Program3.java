class Teacher {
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
public class Program3
{
		public static void main(String[] args) 
		{
		Teacher T=new Teacher();
		T.biodata( "Raju", "BE", 25, "Best teacher");
		System.out.println("Student biodata");
		T.print();
		}
}


	
	
		


