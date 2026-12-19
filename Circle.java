import java.util.Scanner;

class Circle {
    double radiusInMm;
     Circle (double radiusInMm){
this.radiusInMm = radiusInMm;
     }
     double getCircumference(){
         return 2*radiusInMm*Math.PI;
     }
     double getArea(){
         return Math.PI*Math.pow(radiusInMm,2);


     }

    @Override
    public String toString() {
        return "Circle Properties:" +
                " Radius in mm :"+radiusInMm+
                "  , Circumference in mm :"+getCircumference()+
                ", Area in mm :"+getArea();
    }

    static void main(String[] args) {
         Scanner input = new Scanner(System.in);
         System.out.println("To print the Properties of the circle\n\n");
         System.out.print("Radius of the circle :");
         double radius = input.nextDouble();
         Circle circle = new Circle(radius);
        System.out.println(circle);

     }

}




