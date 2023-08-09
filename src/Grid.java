import java.awt.Graphics;
import java.awt.Point;

public class Grid {
  // fields
  Cell[][] cells = new Cell[20][20];
  Stage stage;
  
  // constructors
  public Grid() {



    for(int i=0; i<cells.length; i++) {
      for(int j=0; j<cells[i].length; j++) {
        cells[i][j] = new Cell(10+Cell.size*i, 10+Cell.size*j);
      }
    }
  }
  // methods
  public void paint(Graphics g, Point mousePos) {

    

    for(int i=0; i<cells.length; i++) {
      for(int j=0; j<cells[i].length; j++) {
        cells[i][j].paint(g, mousePos);
      }
    }

    // Must constantly redraw actors, because grid is being redrawn as well.

    //if (stage == null) { // Run once with the first paint method; assumes there are at least 3 cells to assign actors.
      /*
      System.out.println(cells[0][0]);
      System.out.println(cells[0][1]);
      System.out.println(cells[0][2]);
      */

      stage = new Stage(this); // actor needs a type, a cell, and the grid graphics object.
      stage.addActor(1,cells[0][0],g);
      stage.addActor(2,cells[0][1],g);
      stage.addActor(3,cells[0][2],g);
    //}

  }
}
