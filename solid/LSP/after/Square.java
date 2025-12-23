package LSP.after;

public class Square implements IShape {
    private int side;
    public Square(int side){
        this.side=side;
    }
    @Override
    public int getArea() {
        return side * side;
    }
}
