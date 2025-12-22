package OCP.before;

public class AreaCalculator {
    public double calculateArea(Object shape){
        if(shape instanceof Rectangle rectangle){
            return rectangle.getWidth()*rectangle.getHeight();
        } else if (shape instanceof Circle circle) {
            return  Math.PI*circle.getRaduis()*circle.getRaduis();
        }
        throw  new IllegalArgumentException("Unknown shape");
    }
}
