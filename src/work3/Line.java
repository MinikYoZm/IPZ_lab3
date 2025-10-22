package work3;

/**
 * У шаблоні адаптер цей клас виступає в ролі адаптованого класу
 */
public class Line {
    private final Point start;
    private final Point end;

    public Line(Point start, Point end) {
        this.start = start;
        this.end = end;
    }

    /**
     * Метод заглушка, що імітує малювання лінії
     */
    public void draw() {
        System.out.println("Метод draw(Line) з параметрами start=" + start + ", end=" + end + " [Екранні координати]");
    }
}