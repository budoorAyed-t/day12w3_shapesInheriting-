public class Square extends Rectangle{

    public Square(){

    }
    public Square(double side){
        super(side, side);
    }
    public Square(double side, String color, boolean filled){
        super(side, side, color, filled);
    }

    @Override
    public double getWidth() {
        return super.getWidth();
    }
    public void setWidth(double side){
        super.setWidth(side);
        super.setLength(side);
    }
    public String toString(){
        return String.format("A Square with side=%.2f, which is a subclass of %s", getWidth(), super.toString());
    }
}
