package lab;

public class NameUsn {
	private String name;
	private String usn;
	private String collegename;
public NameUsn (String name, String usn, String collegename  ) {
	this.name=name;
	this.usn=usn;
	this.collegename=collegename;
	
}
public static void main (String[]args) {
	NameUsn s1= new NameUsn ("Bhuvan mr","1bi01","Bangalore institute of technology");
	NameUsn s2= new NameUsn ("Namitha bm ", "1bi02","bmsce");
  System.out.println(s1.name+" "+s1.usn+" "+s1.collegename +" ");
  System.out.println(s2.name+" "+s2.usn+" "+s2.collegename +" ");
  
}
}
