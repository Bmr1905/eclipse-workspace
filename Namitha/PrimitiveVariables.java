
public class PrimitiveVariables {
		
	static void foo(int i) {
		i = 5;
		}



public static void main(String[] args) {
	int i = 3;
	foo(i);
	System.out.println(i); // prints 3
	}

}