package LSP.before;

public class Main {
    public static void main(String[] args) {
       Rectangle rectangle =new Rectangle();
       rectangle.setHeight(4);
       rectangle.setWidth(5);
       System.out.println("Aire du rectangle ="+rectangle.getArea());

       Rectangle rectangle1=new Square();
       rectangle1.setWidth(5);
       rectangle1.setHeight(4);
       System.out.println("Aire du rectangle ="+rectangle1.getArea());
    }
}