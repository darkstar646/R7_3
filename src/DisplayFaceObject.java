//R7_3
public class DisplayFaceObject extends MyFrame2{
	int n=2;
	double a=1.1+0.05*2;
	
	double w1=20;
	double h1=24;
	double w2=240;
	double h2=200;
	
	public void run() {
		Face face1=new Face(50,50,w1,h1);
		Face face2=new Face(200,100,w2,h2);
		
		for(int i=0; i<150; i++) {
			clear();
			face1.draw(this);
			face2.draw(this);
			
			/*System.out.println(face1.w);
			System.out.println(w1);*/
			
			face1.w*=a;
			face1.h*=a;
			face2.w*=1/a;
			face2.h*=1/a;
			
			if(face1.w>=10*w1 || face1.w<=w1) {
				a=1/a;
			}
			
			sleep(0.1);
			
		}
	}
	
	public static void main(String[] args) {
		MyFrame2 f=new  DisplayFaceObject();
	}

}

