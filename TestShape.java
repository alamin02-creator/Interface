
package Interface;


 interface Shape{
    double getArea();
}

 class Rectangle implements Shape{
    double length;
    double width;
    
    Rectangle(double length, double width){
        this.length = length;
        this.width = width;
    }
    
     @Override
     public double getArea(){
         double area = length*width;
         System.out.println("Area of rectangle: "+area);
         return area;
}
}
class Circle implements Shape{
    double radius;
    
    Circle(double radius){
        this.radius = radius;
    }
    @Override
    public double getArea(){
       double  area = Math.PI*radius*radius;
        System.out.println("Area of circle: "+area);
        return area;
    }
}
 class Triangle implements Shape{
    double base;
    double height;
    Triangle(double base,double height){
        this.base = base;
        this.height = height;
    }
    @Override
    public double getArea(){
       double  area = 0.5*base*height;
         System.out.println("Area of Triangle: "+area);
         return area;
    }
}
public class TestShape {
    public static void main(String[] args){
        Rectangle r1 = new Rectangle(10,5);
        r1.getArea();
        
        Circle c1 = new Circle(5);
        c1.getArea();
        
        Triangle t1 = new Triangle(5,10);
        t1.getArea();
    }
}
