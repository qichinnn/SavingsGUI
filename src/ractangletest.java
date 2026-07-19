public class ractangletest {
    public static void main(String[] args){
        rectangle r1 =new rectangle();
        rectangle r2 = new rectangle(5,10);

        r1.setheight(3);
        r1.setwidth(4);

        System.out.println ("Height of ractangle 1: " + r1.gethight());
        System.out.println ("Width of ractangle 1: " + r1.getwidth());
        System.out.println ("Height of ractangle 2: " + r2.gethight());
        System.out.println ("Width of ractangle 2: " + r2.getwidth());  


    }
}
