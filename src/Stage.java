
import java.awt.Graphics;

public class Stage {

    Grid grid;
    Actor actors[] = new Actor[3];
    int nextFree = 0;
    
    public Stage(Grid gg) {
        grid = gg;
    }

    public void addActor(int type, Cell place, Graphics g) {
        actors[nextFree] = new Actor(type, place, g);
        nextFree++;
    }

}

