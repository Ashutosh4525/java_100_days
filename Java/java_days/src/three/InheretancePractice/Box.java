package three.InheretancePractice;

public class Box {
    double width, height, depth;

    // Constructor 1: No-argument constructor
    public Box() {
        width = height = depth = 0; // Initialize with default values
    }

    // Constructor 2: Constructor with all dimensions
    public Box(double w, double h, double d) {
        width = w;
        height = h;
        depth = d;
    }

    // Constructor 3: Constructor for a cube (equal dimensions)
    public Box(double side) {
        width = height = depth = side;
    }

    public static void main(String[] args) {
        Box box1 = new Box(); // Calls Constructor 1
        Box box2 = new Box(10, 20, 15); // Calls Constructor 2
        Box box3 = new Box(7); // Calls Constructor 3

        System.out.println("Box1 dimensions: " + box1.width + ", " + box1.height + ", " + box1.depth);
        System.out.println("Box2 dimensions: " + box2.width + ", " + box2.height + ", " + box2.depth);
        System.out.println("Box3 dimensions: " + box3.width + ", " + box3.height + ", " + box3.depth);
    }
}
