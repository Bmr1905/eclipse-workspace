
public class Point {
	int x, y;
	
	
	public static void main(String[] args) {
	Point p1 = new Point();
	Point p2 = new Point();
	boolean b1 = (p1 == p2);
	System.out.print(b1);
	p1.x=5;
	p2.x=6;
	g.fillOval(p1.x, p1.y, 3, 3);
	g.drawstring("("+p1.x+","+p1.y+")", p1.x, p1.y);
	}
	draw(p1, g);

}
