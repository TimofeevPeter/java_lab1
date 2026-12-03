import java.util.List;
import java.util.stream.Collectors;

public class PointStream {

    public static Polyline toPolyline(List<Point> points) {
        List<Point> result = points.stream()
                .distinct()
                .sorted((a, b) -> Double.compare(a.getX(), b.getX()))
                .map(p -> new Point(p.getX(), Math.abs(p.getY())))
                .collect(Collectors.toList());

        return new Polyline(result);
    }
}
