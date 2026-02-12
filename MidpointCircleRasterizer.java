import java.util.ArrayList;
import java.util.List;

class MidpointCircleRasterizer implements LineRasterizer {
    @Override
    public Point[] rasterize(Point p1, Point p2) {
        List<Point> points = new ArrayList<>();
  
        int centerX = p1.x;
        int centerY = p1.y;
        int radius = (int) Math.sqrt(Math.pow(p2.x - p1.x, 2) + Math.pow(p2.y - p1.y, 2));

        int x = 0;
        int y = radius;
        int d = 1 - radius;


        drawCirclePoints(points, centerX, centerY, x, y);

        while (x < y) {
            x++;
            if (d < 0) {
                d += 2 * x + 1;
            } else {
                y--;
                d += 2 * (x - y) + 1;
            }
            drawCirclePoints(points, centerX, centerY, x, y);
        }
        return points.toArray(new Point[0]);
    }

    private void drawCirclePoints(List<Point> points, int cx, int cy, int x, int y) {
       
        points.add(new Point(cx + x, cy + y));
        points.add(new Point(cx - x, cy + y));
        points.add(new Point(cx + x, cy - y));
        points.add(new Point(cx - x, cy - y));
        points.add(new Point(cx + y, cy + x));
        points.add(new Point(cx - y, cy + x));
        points.add(new Point(cx + y, cy - x));
        points.add(new Point(cx - y, cy - x));
    }
}