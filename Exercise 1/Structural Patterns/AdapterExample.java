interface Shape {
    double area();
}

class LegacyRectangle {
    private final double w, h;
    public LegacyRectangle(double w, double h) { this.w = w; this.h = h; }
    public double computeSize() { return w * h; }
}

class RectangleAdapter implements Shape {
    private final LegacyRectangle legacy;
    public RectangleAdapter(LegacyRectangle legacy) { this.legacy = legacy; }
    public double area() { return legacy.computeSize(); }
}

public class AdapterExample {
    public static void main(String[] args) {
        LegacyRectangle legacy = new LegacyRectangle(10, 20);
        Shape shape = new RectangleAdapter(legacy);
        System.out.println("Area via adapter: " + shape.area());
    }
}
