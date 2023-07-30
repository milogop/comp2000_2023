import javax.swing.*;
import java.awt.*;

public class Main extends JFrame{
    public static void main(String[] args) throws Exception {
        System.out.println("Red vs. Blue");
        Main window = new Main();
    }

    class Canvas extends JPanel {
        public Canvas() {
            setPreferredSize(new Dimension(720, 720));
        }

        @Override
        public void paint (Graphics g) {
            for (int x = 0; x < 20; x+=1) {
                for (int y = 0; y < 20; y+=1) {
                    g.setColor(Color.BLACK);
                    g.drawRect(x*35+10,y*35+10,35,35);
                    g.setColor(Color.GREEN);
                    g.fillRect(x*35+10,y*35+10,35,35);
                }
            }
        }
    }

    private Main() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Canvas canvas = new Canvas();
        this.setContentPane(canvas); //Draws the canvas items to the screen "Window"
        this.pack();
        this.setVisible(true);
    }

    
}

