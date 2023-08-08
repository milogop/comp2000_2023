import javax.swing.*;
import java.awt.*;


public class Cell extends JPanel { // JPanel = an area to 'draw' onto.
    int id;
    int x;
    int y;
    int borderSpace;
    int tileSize;
    int offset;

    public Cell(int givenID, Graphics canv, int x,int y,int borderSpace,int tileSize, int offset) {
       id = givenID;

        // This didn't work before because I created the cell's own paint method and put this in here.
        // Grid JPanel had been assigned dimensions + linked to window, so 'graphics' object passed innate to grid paint...
        // ...is what affects screen. Creating a new paint method in the cell causes it to incorrectly draw to non-built...
        // canvas window.
       
       this.x = x;
       this.y = y;
       this.borderSpace = borderSpace;
       this.tileSize = tileSize;
       this.offset = offset;

       drawNeutral(canv);
    }

    public void drawNeutral(Graphics canv) {
        canv.setColor(Color.BLACK);
        canv.drawRect((x*offset)+borderSpace,(y*offset)+borderSpace,tileSize,tileSize); 
        canv.setColor(Color.GREEN);
        canv.fillRect((x*offset)+borderSpace,(y*offset)+borderSpace,tileSize,tileSize);
    }

    public void drawActive(Graphics canv) {
        canv.setColor(Color.BLACK);
        canv.drawRect((x*offset)+borderSpace,(y*offset)+borderSpace,tileSize,tileSize); 
        canv.setColor(Color.GRAY);
        canv.fillRect((x*offset)+borderSpace,(y*offset)+borderSpace,tileSize,tileSize);
    }

    public int getID() {
        //System.out.println("This cell ID is "+this.id);
        return id;
    }
}
