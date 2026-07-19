public class character {

    public static void main(String[] args) {
        char ch1 = 'A';
        char ch2 = '8';
        char ch3 = ' ';

        System.out.println("Character 1: " + ch1);
        System.out.println("Is Letter: " + Character.isLetter(ch1));
        System.out.println("Is Digit: " + Character.isDigit(ch1));
        System.out.println("Is Whitespace: " + Character.isWhitespace(ch1));

        System.out.println("Character 2: " + ch2);
        System.out.println(".IsLetter:" + Character.isLetter(ch2));           
        System.out.println(".IsDigit:" + Character.isDigit(ch2));
        System.out.println(".IsWhitespace:" + Character.isWhitespace(ch2));   

        System.out.println("Character 3: " + ch3);
        System.out.println(".IsLetter:" + Character.isLetter(ch3)); 
        System.out.println(".IsDigit:" + Character.isDigit(ch3));
        System.out.println(".IsWhitespace:" + Character.isWhitespace(ch3));
    }
    
}
