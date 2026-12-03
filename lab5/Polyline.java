import java.util.List;

public class Polyline {

    private final List<ru.timofeev.point.Point> points;

    public Polyline(List<ru.timofeev.point.Point> points) {
        this.points = points;
    }

    public List<ru.timofeev.point.Point> getPoints() {
        return points;
    }

    @Override
    public String toString() {
        return "Линия" + points;
    }


}
