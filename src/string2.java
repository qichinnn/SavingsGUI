public class string2 {

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("I like Java");
        System.out.println("Original StringBuffer: " + sb);

        sb.insert(2," really ");
        System.out.println("After insert: " + sb);

        sb.replace(14,19," Python");
        System.out.println("After replace: " + sb);

        

        sb.delete(2,9);
        System.out.println("After delete: " + sb);
        

    }
    
}
