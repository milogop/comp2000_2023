import java.awt.Color;
import java.awt.Graphics;

public class Actor {

    public int activeSub = 0;
    public static Cell gridLoc;

    public Dog DogTypeActive = null;
    public Cat CatTypeActive = null;
    public Bird BirdTypeActive = null;

    public Actor(int type, Cell place, Graphics g) {
        if (type == 1) {
            DogTypeActive = new Dog(g);
            activeSub = 1;
            System.out.println("Created dog");
        }
        if (type == 2) {
            CatTypeActive = new Cat(g);
            activeSub = 2;
             System.out.println("Created cat");
        }
        if (type == 3) {
            BirdTypeActive = new Bird(g);
            activeSub = 3;
             System.out.println("Created bird");
        }
        gridLoc = place;
    }


}


class Dog {

    

    public Dog(Graphics g) {
        paint(g, Actor.gridLoc);
    }
    
    public void paint(Graphics g, Cell c) {
        
        g.setColor(Color.WHITE);
        //g.fillRect(x, y, size, size);
        g.setColor(Color.BLACK);
        //g.drawRect(x, y, size, size);
        
    }
}

class Cat {

    public Cat(Graphics g) {
        paint(g, Actor.gridLoc);
    }

    public void paint(Graphics g, Cell c) {
    }

}

class Bird {

    public Bird(Graphics g) {
        paint(g, Actor.gridLoc);
    }

    public void paint(Graphics g, Cell c) {
    }

}