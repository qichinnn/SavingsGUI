 class dog extends animal {

        private String breed;

        dog(String name, String breed) {
            this.name = name;
            this.breed = breed;
        }
    

    void MakeSound() {
        System.out.println("DOG BARKS!!!");
    }

    
    public static void main(String[] args) {
        dog d1 = new dog("hoiyee","chiwawa");
        d1.makeSound();
    }
    
}

