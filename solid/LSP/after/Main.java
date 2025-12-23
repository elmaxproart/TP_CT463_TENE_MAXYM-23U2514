package LSP.after;

public class Main {
    public static void main(String[] args) {
        IShape square=new Square(3);
        IShape rectangle =new Rectangle(3,4);
        System.out.println("Square Area : '"+square.getArea());
        System.out.println("Square Area : '"+rectangle.getArea());
    }
}