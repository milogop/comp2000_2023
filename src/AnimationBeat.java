public class AnimationBeat {
    private long started;
    private long a; // length of phase a
    private long b; // length of phase b
    private long c; // length of phase c

    public boolean enteredA = true; // must start with A to ensure correct ordering. *Due to c-b-a  availability
    public boolean enteredB = false;
    public boolean enteredC = false;

    private static AnimationBeat uniqueInstance;
   
    private AnimationBeat() {
        started = System.currentTimeMillis();
        this.a = 5000;
        this.b = 500;
        this.c = 500;
    }

    public static AnimationBeat get_instance() {
        if (uniqueInstance == null) {
            uniqueInstance = new AnimationBeat();
            System.out.println("Created animationBeat");
        }
        return uniqueInstance;
    }

    // returns which phase the animation is currently in
    public char inPhase() {
        long currTime = System.currentTimeMillis();
        long rem = (currTime - started) % (a + b + c);
        if (rem > a + b) {
            return 'c';
        } else if (rem > a) {
            return 'b';
        } else {
            return 'a';
        }
    }

    // returns a number (out of 100) showing the percentage completion of this phase
    public long phaseCompletion() { 
        long currTime = System.currentTimeMillis();
        long rem = (currTime - started) % (a + b + c);
        if (rem > a + b) {
            return ((rem -a - b) * 100) / c;
        } else if (rem > a) {
            return ((rem - a) * 100) / b;
        } else {
            return rem * 100 / a;
        }

    }
}