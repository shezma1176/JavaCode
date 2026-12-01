class Circle{
    private double radius;
    
    public Circle(double radius){
        this.radius = radius;
    }
    
    public double getRadius(){
        return radius;
    }
    
    public double area(){
        return Math.PI * radius * radius;
    }
    
    public double circumferrence(){
        return 2 * Math.PI * radius;
    }
}

public class Shape{
    public static void main (String[] args) {
        Circle circle = new Circle(5.0);
        
        System.out.println("Radius: " + circle.getRadius());
        System.out.println("Area: " + circle.area());
        System.out.println("circumferrence: " + circle.circumferrence());
    }
}
