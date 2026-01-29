package lab;

public class Class25Oct{

public static void main(String[]args) {
	
	int x= 2;
	int y = 5;
	x *= 3+y+x;
	System.out.println(x+" "+y);
	for(int i=-2; i<=13; i++) {
		System.out.print("*");
		System.out.print("**");
	}	
	int total = 0;
	for(int a=1; a<=4; a++) {
		for(int b = 1; b<= a ; b++) {
			
			total += a;
		}
	System.out.println(total);
	}
	
}

}
