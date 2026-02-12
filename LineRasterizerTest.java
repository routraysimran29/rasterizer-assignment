import processing.core.PApplet;

class Point {
    int x, y;
    float intensity = 1.0f;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    Point(int x, int y, float intensity) {
        this.x = x;
        this.y = y;
        this.intensity = intensity;
    }
}

public class LineRasterizerTest extends PApplet {
    final int GRID_SIZE = 50;
    final int CELL_SIZE = 10;
    final int CANVAS_SIZE = GRID_SIZE * CELL_SIZE;

    Point endpoint1, endpoint2, dragging = null;
    final int ENDPOINT_RADIUS = 8;

    LineRasterizer rasterizer;
    int mode = 0;
    String modeName = "Bresenham";

    public void settings() {
        size(500, 500);
    }

    public void setup() {
        endpoint1 = new Point(10, 10);
        endpoint2 = new Point(40, 35);
        updateRasterizer();
    }

    public void updateRasterizer() {
        switch (mode) {
            case 0:
                rasterizer = new BresenhamRasterizer();
                modeName = "Bresenham";
                break;
            case 1:
                rasterizer = new DDARasterizer();
                modeName = "DDA";
                break;
            case 2:
                rasterizer = new MidpointCircleRasterizer();
                modeName = "Midpoint Circle";
                break;
            case 3:
                rasterizer = new WuRasterizer();
                modeName = "Wu (Anti-aliased)";
                break;
        }
    }

    public void draw() {
        background(255);

        // 1. Draw grid
        stroke(220);
        for (int i = 0; i <= GRID_SIZE; i++) {
            line(i * CELL_SIZE, 0, i * CELL_SIZE, CANVAS_SIZE);
            line(0, i * CELL_SIZE, CANVAS_SIZE, i * CELL_SIZE);
        }

        Point[] rasterizedPixels = rasterizer.rasterize(endpoint1, endpoint2);
        noStroke();
        for (Point p : rasterizedPixels) {

            fill(100, 100, 255, p.intensity * 255);
            rect(p.x * CELL_SIZE, p.y * CELL_SIZE, CELL_SIZE, CELL_SIZE);
        }


        fill(0);
        textSize(16);
        text("Mode: " + modeName, 20, 30);
        textSize(12);
        text("Press 'M' to switch modes", 20, 50);
       
        stroke(255, 0, 0, 100);
        line(endpoint1.x * CELL_SIZE + 5, endpoint1.y * CELL_SIZE + 5, 
             endpoint2.x * CELL_SIZE + 5, endpoint2.y * CELL_SIZE + 5);

        fill(255, 100, 100);
        ellipse(endpoint1.x * CELL_SIZE + 5, endpoint1.y * CELL_SIZE + 5, 16, 16);
        ellipse(endpoint2.x * CELL_SIZE + 5, endpoint2.y * CELL_SIZE + 5, 16, 16);
    }

    public void keyPressed() {
        if (key == 'm' || key == 'M') {
            mode = (mode + 1) % 4;
            updateRasterizer();
        }
    }

    public void mousePressed() {
        float d1 = dist(mouseX, mouseY, endpoint1.x * CELL_SIZE + 5, endpoint1.y * CELL_SIZE + 5);
        float d2 = dist(mouseX, mouseY, endpoint2.x * CELL_SIZE + 5, endpoint2.y * CELL_SIZE + 5);
        if (d1 < 10) dragging = endpoint1;
        else if (d2 < 10) dragging = endpoint2;
    }

    public void mouseDragged() {
        if (dragging != null) {
            dragging.x = constrain(mouseX / CELL_SIZE, 0, GRID_SIZE - 1);
            dragging.y = constrain(mouseY / CELL_SIZE, 0, GRID_SIZE - 1);
        }
    }

    public void mouseReleased() { dragging = null; }

    public static void main(String[] args) {
        PApplet.main("LineRasterizerTest");
    }
}