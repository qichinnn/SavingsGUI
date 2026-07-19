class Circle {
    double radius;
    static int numberOfObjects = 0;

    Circle(){
        radius = 10;
        numberOfObjects++;

    }

    Circle(double r){
        radius = r;
        numberOfObjects++;

    }

    
}

    public class Main {
        public static void main(String[] args) {
            Circle c1 = new Circle();

            Circle c2 =new Circle(25);

            System.out.println ("Radius of circle 1: " + c1.radius);
            System.out.println ("Radius of circle 2: " + c2.radius);
            System.out.println ("Total of the circle " + c1.numberOfObjects );
            System.out.println ("Total of the circle " + c2.numberOfObjects );

        }
    }

