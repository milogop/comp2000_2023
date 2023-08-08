
import javax.swing.*;
import java.awt.*;

import java.awt.event.*;

public class Grid extends JPanel implements MouseMotionListener { // JPanel = an area to 'draw' onto.
    public int pxSiz;
    public int tilNum;
    public int borderSpace;
    public int tileSize; // 35;
    public Cell contents[];
    public Main parent;

    public Grid(int size, Main parent) { // A constructor to give the panel a default size.
        setPreferredSize(new Dimension(size,size));
        tilNum = 20;
        borderSpace = 20; // This is the initial gap between the grid and the top left window edge.
        pxSiz = size;
        tileSize = pxSiz / tilNum;
        contents = new Cell[tilNum*tilNum];

        this.parent = parent; // Gives the grid the ability to reference main function, for 'process' function activation.
        
        this.addMouseMotionListener(this);
    }

    @Override // override the in-built 'paint' method of canvas class.
    public void paint (Graphics g) {  
        int i = 0; // Pointer
        int offset = pxSiz/tilNum;

        Point pos = getMousePosition(); // only works when paint is called by a window change. How to do constant?
        System.out.println("pos "+pos); // I will need a mouse motion listener function to be able to re-call paint()!

        System.out.println("Called Paint");

        for (int x = 0; x < tilNum; x+=1) {
            for (int y = 0; y < tilNum; y+=1) {
                contents[i] = new Cell(i,g,x,y,borderSpace,tileSize,offset);
                

                // This overwrites the newly drawn cell by checking mouse pos. Rerun with repaint() on mouse move below.
                if (pos != null) {
                    if ((pos.x >= (x*offset)+borderSpace) && (pos.x <= (x*offset)+borderSpace + tileSize)) {
                        System.out.println("Mouse in x range of "+i);
                        contents[i].drawActive(g);
                    }
                    if ((pos.y >= (y*offset)+borderSpace) && (pos.y <= (y*offset)+borderSpace + tileSize)) {
                        System.out.println("Mouse in y range of "+i);
                        contents[i].drawActive(g);
                    }
                }


                i++;
            }
        }

        if (parent.gridFilled == false) { // Runs main.java's 'post-grid-filled' main sub function, but only once.
            parent.gridFilled = true;
            parent.process();
        }

    }

    @Override
    public void mouseMoved(MouseEvent e) {
        System.out.println("Mouse moved");
        repaint(); // AYYYY WOOOOO it worked!!!
        return;
     }
 
    @Override
    public void mouseDragged(MouseEvent e) {
        return;
    }

}