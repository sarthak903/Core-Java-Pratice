package Rectangle;

public class Recatangle {

        public double length;
        public double width;

        public Recatangle(double length, double width) {
            this.length = length;
            this.width = width;
        }
        public double calculateArea(){
            return length*width;
        }
        public double calculatePerimeter(){
            return 2*(length+width);
        }
        public void displayDetails(){
            System.out.println("Length :" + length);
            System.out.println("Width :" + width);
            System.out.println("Area :" + calculateArea());
            System.out.println("Perimeter :" + calculatePerimeter());

        }

        @Override
        public String toString() {
            return "Recatangle" +
                    "length=" + length +
                    ", width=" + width
                    ;
        }
    }

