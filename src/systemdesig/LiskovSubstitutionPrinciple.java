package systemdesig;


//class Rectangl1{
//	int width, height; 
//	public void setWidth(int w) { width = w; } 
//	public void setHeight(int h) { height = h; } 
//
//}
//class Square1 extends Rectangl1 { 
//@Override
//public void setWidth(int w) {
//	super.setWidth(w);
//	super.setHeight(w); //force both sides to be equal
//}
//} 

interface Shape1{
double area();
}

class Rect implements  Shape1{
	int j=0;
    int h=0;
	Rect(int j,int w){
		this.j=j;
		this.h=h;
	}
	public double area() {
		return j*h;
	}
}
class Sq implements Shape1{
	int side;
	public Sq(int side){
		this.side=side;
		}
	public double area() {
		return side*side;
	}
}
class AreaCalc{
	public double areacalc(Shape1 sh) {
		return sh.area();
	}
}
public class LiskovSubstitutionPrinciple {
	public static void main(String[]args) {
		AreaCalc ac=new AreaCalc();
		Shape1 sh=new Sq(12);
		System.out.print(ac.areacalc(sh));
		
	}
}
