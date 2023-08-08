import javax.swing.*;
import java.awt.*;

import java.awt.event.*;

/* Draw a 20 by 20 grid on a 720x720 window. */
/* Each cell in the grid should be 35 pixels high and wide */
/* and the grid should be drawn 10 pixels off the top and left borders of the screen.*/

public class Main extends JFrame{ // Main becomes a JFrame class (which lets you create a window)
    
    public boolean gridFilled = false;
    public Grid canvas;
    public static void main(String[] args) throws Exception {
        Main window = new Main(); // Constructor for the Jframe window. Runs before main every time??
    }

    private Main() { // Grid creation
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // class method that lets me press x to close GUI.
        canvas = new Grid(1000,this); // Instantiates the drawing area, with window size 750.
        this.setContentPane(canvas); // Sets the 'content' of this jframe to be whatever is on the jpanel.
        this.pack(); // (don't really need to understand - it relates to 'geometry management')
        this.setVisible(true); // Makes the instantiated JFrame actually visible.        
    }

    public void process() { // Substitute for 'main' - which only runs once grid has been painted/populated.
        System.out.println("Called Main.java's Process function");
        
        System.out.println(canvas.contents); // Why aren't they initialised immediately?
        System.out.println(canvas.contents.length); // Why aren't they initialised immediately?
        for (int i = 0; i < canvas.contents.length; i++) {
            if (canvas.contents[i] != null) {
                canvas.contents[i].getID(); // testing the compartmentalising.
            }
            else {
                System.out.println("Break");
                break;
            }
        }

        // ---- in this function you can reference every cell, as they are no longer null ------
        
        /*
        while (true) {
            canvas.repaint();
        }
        */


    }


}


