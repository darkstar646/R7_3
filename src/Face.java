//R7_3
public class Face {
	int x,y;
	double w,h;
	public Face(int x, int y, double w, double h) {
		this.x=x;
		this.y=y;
		this.w=w;
		this.h=h;
	}
	public void draw(MyFrame2 frame) {
		frame.fillOval(x,y,2*w/5,4*h/6);
		frame.fillOval(x+3*w/5,y,2*w/5,4*h/6);
		frame.fillRect(x,y+5*h/6,5*w/5,h/6);
	}
}