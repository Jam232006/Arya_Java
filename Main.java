/******************************************************************************

Welcome to GDB Online.
  GDB online is an online compiler and debugger tool for C, C++, Python, PHP, Ruby, 
  C#, OCaml, VB, Perl, Swift, Prolog, Javascript, Pascal, COBOL, HTML, CSS, JS
  Code, Compile, Run and Debug online from anywhere in world.

*******************************************************************************/
public class Main {

    String carNumber;
    String modelName;
    String color;
    double price;

    // Constructor
    Main(String carNumber, String modelName, String color, double price) {
        this.carNumber = carNumber;
        this.modelName = modelName;
        this.color = color;
        this.price = price;
    }

    void display() {
        System.out.println("Car Number: " + carNumber);
        System.out.println("Model Name: " + modelName);
        System.out.println("Color: " + color);
        System.out.println("Price: " + price);
    }

    public static void main(String[] args) {

        Main car1 = new Main("MH12AB1234", "BMW", "White", 1500000);
        Main car2 = new Main("MH14XY5678", "Honda City", "Black", 1200000);
        Main car3 = new Main("MH14XY5788", "Maruti Suzuki", "Black", 1980000);

        System.out.println("Details of Car 1:");
        car1.display();

        System.out.println("\nDetails of Car 2:");
        car2.display();

        System.out.println("\nDetails of Car 3:");
        car3.display();
    }
}

