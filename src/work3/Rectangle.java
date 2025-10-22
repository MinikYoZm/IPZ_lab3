package work3;

/**
 * Виступає адаптером в шаблоні адаптер
 */
public class Rectangle implements IDrawableShape {
    private final Line[] sides = new Line[4];

    /**
     * логіка адаптації
     * @param center
     * @param width
     * @param height
     * @param screen
     */
    public Rectangle(Point center, int width, int height, Screen screen) {
        int halfW = width / 2, halfH = height / 2;
        Point tl = new Point(center.x - halfW, center.y + halfH);
        Point tr = new Point(center.x + halfW, center.y + halfH);
        Point br = new Point(center.x + halfW, center.y - halfH);
        Point bl = new Point(center.x - halfW, center.y - halfH);
        this.sides[0] = new Line(screen.toScreenCoords(tl), screen.toScreenCoords(tr));
        this.sides[1] = new Line(screen.toScreenCoords(tr), screen.toScreenCoords(br));
        this.sides[2] = new Line(screen.toScreenCoords(br), screen.toScreenCoords(bl));
        this.sides[3] = new Line(screen.toScreenCoords(bl), screen.toScreenCoords(tl));
    }

    /**
     * Реалізуємо метод з інтерфейсу IDrawableShape
     */
    @Override
    public void draw() {
        System.out.println("   draw(Rectangle) малювання чотирьма об'єктами Line:");
        for (Line side : this.sides) {
            side.draw();
        }
    }
}