class exam {
    
    String Quiz1 = "5%";
    String Quiz2 = "10 MARKS";

static class test extends exam {

    String Q1 = Quiz1;
    String Q2 = Quiz2;
    
    public static void main(String[] args) {
        test t  = new test();

        
    

    System.out.println ("Object Q1 && AttributeQuiz 1: " + t.Q1);
    System.out.println ("Object Q2 && AttributeQuiz 2: " + t.Q2);
    }
}

}
