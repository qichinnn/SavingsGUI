public class PROG103 {
    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Lim");

        sb.append("En En");
        sb.insert(3," ");
        System.out.println(sb);

        sb.reverse();
        System.out.println(sb);
}

}