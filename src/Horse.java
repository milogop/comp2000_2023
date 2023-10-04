import java.awt.Color;
import java.awt.Graphics;

public class Horse extends Actor {
  // Task 22
  
  Motif horseImage;

  // the main difference is using an image, instead of drawing from an arraylist of polygons.

  // Constructor: 
  public Horse(Cell inLoc, Boolean isHuman) {
    super(inLoc, Color.RED, isHuman, 3); // still need a super constructor for actor. 
    // instead of setPoly, we do horseImage shit here.
    horseImage = new Motif("assets/Chess_tile_nl.png");

    System.out.println("horse created test");
  }

  @Override
  protected void setPoly() {
    System.out.println("Ignore this");
    // TODO Auto-generated method stub
    //throw new UnsupportedOperationException("Unimplemented method 'setPoly'");
  }

  public void paint(Graphics g) {
    Float phase =  AnimationBeat.get_instance().phaseCompletion() / 100.0f; // 0.5f;
    horseImage.draw(g, loc.x, loc.y, Color.getHSBColor(phase, 0.5f, 1.0f));
  }

}
