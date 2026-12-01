import java.util.HashMap;
import java.util.Map;

public class Abiturent {
    private final String lastname;
    private final String name;
    private final int ball1;
    private final int ball2;
    private final int ball3;


    public Abiturent( String lastname, String name, int ball1, int ball2, int ball3) {
        this.lastname = lastname;
        this.name = name;
        this.ball1 = ball1;
        this.ball2 = ball2;
        this.ball3 = ball3;

    }

    public String getLastname() {return lastname;}
    public String getName() {return name;}
    public int getBall1() {return ball1;}
    public int getBall2() {return ball2;}
    public int getBall3() {return ball3;}

    public boolean admitted() {
        return ball1 >= 30 &&
                ball2 >= 30 &&
                ball3 >= 30 &&
                (ball1 + ball2 + ball3) >= 140;

    }

}
