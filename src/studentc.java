class studentc extends person {

    private int studentID;

    studentc(String name, String country, int studentID) {
        super(name, country);
        this.studentID = studentID;
    }

    void display() {
        super.display();
        System.out.println("Student ID: " + studentID);
    }
    public static void main(String[] args) {
        studentc s1 = new studentc("Lim En En", "Filipina", 12345);
        s1.display();
    }
}
