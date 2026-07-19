public class string {

    public static void main(String[] args) {
    StringBuffer sb = new StringBuffer("Hello");
    String extra = " World";

    System.out.println("Original StringBuffer: " + sb);
    sb.append(extra);
    System.out.println("After append: " + sb);
    sb.reverse();
    System.out.println("After reverse: " + sb);

    }
    
}
