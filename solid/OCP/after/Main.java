package OCP.after;

public class Main {
    public static void main(String[] args) {
       AreaCalculator2 areaCalculator2 = new AreaCalculator2();
        //utilisation
        System.out.println("refactoring");
       System.out.println("Area = '"+ areaCalculator2.calculateArea(new Rectangle(4,3)) + "'");
       System.out.println("Area = '"+ areaCalculator2.calculateArea(new Circle(12)) + "'");
    }
}