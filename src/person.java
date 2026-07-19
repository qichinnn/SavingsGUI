public class person {
    private String name;
    private String country;

    person(String name,String country){
        this.name = name;
        this.country = country;
    }

    void display(){
        System.out.println("Name:"+name + "Country:"+country);

    }
}
