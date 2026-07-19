public class cbanktest {
    public static void main(String[] args) {
        cbank acc1 = new cbank ( "132907",1000);
        System.out.println ("Original balance: " + acc1.getBalance ());
        
        acc1.setBalance(2000);
        System.out.println("Updated Balance: " + acc1.getBalance());
    }
}
