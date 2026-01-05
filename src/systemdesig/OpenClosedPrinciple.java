package systemdesig;

interface Shape{
	double area();
}


class Circle implements Shape{
	double radius;
	public Circle(double radius) {
		this.radius=radius;
	}
	public double area() {
		return Math.PI * radius * radius;
	}
}
class Rectangle implements Shape{
	double width,height;
	Rectangle(double width,double height){
		this.width=width;
		this.height=height;
	}
	public double area() {
		return width * height;
	}
}

class Square implements Shape{
	public double area() {
		//
		return 0;
	}
}
class Traingle implements Shape{
	public double area() {
		//
		return 0;
	}
}
class AreaCalculator{
	public double calculate(Shape shape) {
		return shape.area();
	}
}


public class OpenClosedPrinciple {
	public static void main(String[] args) {
		Circle circle=new Circle(12.0);
		Rectangle rect=new Rectangle(13.3,12.4);
		AreaCalculator ac=new AreaCalculator();
		ac.calculate(circle);
		System.out.println(ac.calculate(rect));
	}
}
