package edu.corvallis.processing;

public class Confetti {
    // Instance variable: every Confetti object gets its own size
    private int size;
    private int speed;
    private int x;
    private int y;

    // TODO: What else does a piece of confetti need to know about itself?
    // Ideas: x, y, speed, color (r, g, b), rotation, drift



    // Constructor: runs once when a new Confetti object is created
    // No parameters: the piece picks its own random size (3 to 15)
    public Confetti() {
        size = (int)(Math.random()*13+3);
    }

    // Overloaded constructor: the caller chooses the size
    public Confetti(int s) {
        size = s;
    }

    // Getter: lets other classes READ the size
    public int getSize() {
        return size;
    }

    // Setter: lets other classes CHANGE the size
    public void setSize(int s) {
        size = s;
    }

    // TODO: Add a fall() method that moves this piece down the screen

} // end Confetti class