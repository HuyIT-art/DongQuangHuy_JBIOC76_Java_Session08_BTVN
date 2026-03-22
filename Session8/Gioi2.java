package Session8;
import java.util.ArrayList;
public class Gioi2 {
    public class Rectangle{
        private double width;
        private double height;

        public Rectangle(double width, double height){
            setWidth(width);
            setHeight(height);
        }
        public double getWidth(){
            return width;
        }

        public void setWidth(double width){
            if(width < 0){
                System.out.println("Chiều rộng không hợp lệ!");
            }else{
                this.width = width;
            }
        }
        public double getHeight(){
            return height;
        }

        public void setHeight(double height){
            if(height < 0 && height < this.width){
                System.out.println("Chiều rộng không hợp lệ!");
            }else{
                this.height = height;
            }
        }

        public double getArea(){
            return width*height;
        }
        public double getPerimeter(){
            return 2*(width + height);
        }
        public void printInfo(){
            System.out.println("Chiều dai:"+height+", Chiều rông:"+width+
                    ", Diện tích:"+ this.getArea()+", Chu vi:"+this.getPerimeter());
        }

    }
    public static void main(String[] args){
        ArrayList<Double> list = new ArrayList<>();
        Gioi2 g = new Gioi2();
        Rectangle r1 = g.new Rectangle(3,4);
        Rectangle r2 = g.new Rectangle(5,2);
        Rectangle r3 = g.new Rectangle(4.5,3.5);
        r1.printInfo();
        r2.printInfo();
        r3.printInfo();
        if(r1.getArea() > r2.getArea() && r1.getArea() > r3.getArea()){
            System.out.println("Diện tích lớn nhất là r1:"+r1.getArea());
        }else if(r2.getArea() > r1.getArea() && r2.getArea() > r3.getArea()){
            System.out.println("Diện tích lớn nhất là r2:"+r2.getArea());
        }else{
            System.out.println("Diện tích lớn nhất là r3:"+r3.getArea());
        }
    }
}
