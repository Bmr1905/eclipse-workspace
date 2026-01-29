
public class Cse {

	public static void main (String[] args) {
	Student[] student = new Student[90];
	student[0] = new Student("joker1234");
	student[1] = new Student("reader5678");
	System.out.println("Frist student ID is" student[0].usn);
	System.out.println(getDept(student[0]));
}

public static String getMajor(Student student) {
	if(student.dept == null) {
		return "Undeclared";
	}
}
};

