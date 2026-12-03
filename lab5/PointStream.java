import java.util.List;
import java.util.stream.Collectors;

public class PointStream {

    public static Polyline toPolyline(List<point.Point> points) {
        List<point.Point> result = points.stream()
                .distinct()
                .sorted((a, b) -> Double.compare(a.getX(), b.getX()))
                .map(p -> new point.Point(p.getX(), Math.abs(p.getY())))
                .collect(Collectors.toList());

        return new Polyline(result);
    }
}
