package oops;

class Circle{
    public double radius;
    public double area(){
        return Math.PI*radius*radius;
    }
    public double parameter(){
           return Math.PI*2*radius;
    }


}
public class CircleClass {
    public static void main(String[] args) {
        Circle C1=new Circle();
        C1.radius=8;
        System.out.println(C1.area());
        C1.parameter();        
    }
}
