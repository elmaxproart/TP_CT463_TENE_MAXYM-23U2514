package OCP.before;


public class Main {
    public static void main(String[] args) {
        AreaCalculator area =new AreaCalculator();

        System.out.println("Area of this cicle is = " + area.calculateArea(new Circle(12.5))+ " m3");
        System.out.println("Area of this rectangle is = " +  area.calculateArea(new Rectangle(12.4,5.6))+ " m2");
    }
}