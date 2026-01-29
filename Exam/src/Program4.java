 class Student1
 {
	 String Name;
	 String std;
	 double Result;
	 String Branch;
	 
	 public void biodata(String N,String C,double R,String b)
	 { 
		 Name= N;
		 std=C;
		 Result=R;
		 Branch=b;
	 }
	
	 public  void print()
	 { System.out.println("Name"+Name+"Class"+std+"Result"+Result+"Branch"+Branch);
	 }
 }
	 
class Teacher1
{
		String Name;
		String Qual;
		double exp;
		String Ach;
		
		public void biodata (String N,String Q,double E,String A)
		{
			Name=N;
			Qual=Q;
			exp=E;
			Ach=A;
		}
		public void print()
		{
			System.out.println(" Name "+Name+" Qualification "+Qual+" Experience "+exp+" Achievement "+Ach);
		}
			
}

public class Program4 
{
		public static void main(String[] args) 
		{
			Student1 s = new Student1();
			s.biodata("Bhuvan","3rd sem",96.6,"CSE");
			System.out.println ("student biodata");
			s.print();
		
			
			Teacher1 T = new Teacher1();
			T.biodata( "Raju", "BE", 25, "Best teacher");
			System.out.println("Teacher biodata");
			T.print();
		}
}				
 

