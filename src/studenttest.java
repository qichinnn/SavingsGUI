class studentdisplay {
    void display(student s){
        System.out.println ("Student name :" + s.name);
        System.out.println ("Student mark :" + s.mark);
    }
}
public class studenttest {    
    public static void main(String[] args) {
        student s1 = new student("LIM EN EN", "GENIUS!!!");
        student s2 = new student("SIOW HUI HUI","FAIL!!!!!!!");


        System.out.println ("Student name :" + s1.name);
        System.out.println ("Student mark :" + s1.mark);
        System.out.println ("Student name :" + s2.name);
        System.out.println ("Student mark :" + s2.mark);
    }
}


