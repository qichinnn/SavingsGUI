class rectangle {

    private double height;
    private double width;

    rectangle() {
        height =1;
        width = 1;
    }   

rectangle (double height,double width) {

    this.height = height;
    this.width = width;
}

public void setheight (double height) {
    this.height = height;
}

public void setwidth (double width) {
    this.width = width;  
}



public double gethight() {
    return height;
}

public double getwidth()  {
    return width;
    
}
}