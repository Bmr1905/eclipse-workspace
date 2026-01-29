package lab;

import java.util.Scanner;

class Staff {
        	String StaffID, Name, Phone, Salary;
 
        	Scanner in = new Scanner(System.in);
 
        	void read() {
                    	System.out.println("Enter StaffID");
                    	StaffID = in.next();
 
                    	System.out.println("Enter Name");
                    	Name = in.next();
 
                    	System.out.println("Enter Phone");
                    	Phone = in.next();
 
                    	System.out.println("Enter Salary");
                    	Salary = in.next();
        	}
 
        	void display() {
                    	System.out.println("STAFFID: " + StaffID);
                    	System.out.println("NAME: " + Name);
                    	System.out.println("PHONE: " + Phone);
                    	System.out.println("SALARY:" + Salary);
        	}
}
 
 
class Teaching extends Staff {
        	String Domain, Publication;
 
        	void read_Teaching() {
                    	super.read(); // call super class read method
                    	System.out.println("Enter Domain");
                    	Domain = in.next();
                    	System.out.println("Enter Publication");
                    	Publication = in.next();       	
        	}
 
        	void display() {
                    	super.display(); // call super class display() method
                    	System.out.println("DOMAIN: " + Domain);
                    	System.out.println("PUBLICATION:" + Publication);
        	}
}
 
 
class Technical extends Staff {
        	String Skills;
 
        	void read_Technical() {
                    	super.read(); // call super class read method
                    	System.out.println("Enter Skills");
                    	Skills = in.next();
        	}
 
        	void display() {
                    	super.display(); // call super class display() method
                    	System.out.println("SKILLS:" + Skills);
        	}
}
 
 
class Contract extends Staff {
        	String Period;
 
        	void read_Contract() {
                    	super.read(); // call super class read method
                    	System.out.println("Enter Period");
                    	Period = in.next();
        	}
 
        	void display() {
                    	super.display(); // call super class display() method
                    	System.out.println("PERIOD:" + Period);
        	}
}
 
class StaffDetails {
        	public static void main(String[] args) {
 
                    	Scanner in = new Scanner(System.in);
 
                    	System.out.println("Enter number of staff details to be created");
                    	int n = in.nextInt();
 
                    	Teaching T[] = new Teaching[n];
                    	Technical L[] = new Technical[n];
                    	Contract C[] = new Contract[n];
 
                    	// Read Staff information under 3 categories
 
                    	for (int i = 0; i < n; i++) {
                                	System.out.println("Enter Teaching staff information");
                                	T[i] = new Teaching();
                                	T[i].read_Teaching();
                    	}
 
                    	for (int i = 0; i < n; i++) {
                                	System.out.println("Enter Technical staff information");
                                	L[i] = new Technical();
                                	L[i].read_Technical();
                    	}
 
                    	for (int i = 0; i < n; i++) {
 
                                	System.out.println("Enter Contract staff information");
                                	C[i] = new Contract();
                                	C[i].read_Contract();
                    	}
 
                    	// Display Staff Information
                    	System.out.println("\n STAFF DETAILS: \n");
                    	System.out.println("-----TEACHING STAFF DETAILS----- ");
 
                    	for (int i = 0; i < n; i++) {
                                	T[i].display();
                    	}
 
                    	System.out.println();
                    	System.out.println("-----TECHNICAL STAFF DETAILS-----");
                    	for (int i = 0; i < n; i++) {
                                	L[i].display();
                    	}
 
                    	System.out.println();
                    	System.out.println("-----CONTRACT STAFF DETAILS-----");
                    	for (int i = 0; i < n; i++) {
                                	C[i].display();
                    	}
                    	
        	}
}

