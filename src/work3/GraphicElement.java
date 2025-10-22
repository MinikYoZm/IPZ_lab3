package work3;

/**
 * У шаблоні декоратор виступає конкретним компонентом
 * Описує графічний елемент
 */
public class GraphicElement {
    /**
     * Тип елемента
     */
    private String type;

    /**
     * Координата х
     */
    private int x;
    /**
     * Координата y
     */
    private int y;
    /**
     * Ширина
     */
    private int width;
    /**
     * Висота
     */
    private int height;

    /**
     * Конструктор для створення графічного елемента
     * @param type Тип елемента
     * @param x координата X
     * @param y координата Y
     * @param width ширина
     * @param height висота
     */
    public GraphicElement(String type, int x, int y, int width, int height) {
        this.type = type;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int getX() { return x; }
    public void setX(int x) { this.x = x; }

    public int getY() { return y; }
    public void setY(int y) { this.y = y; }

    public int getWidth() { return width; }
    public void setWidth(int width) { this.width = width; }

    public int getHeight() { return height; }
    public void setHeight(int height) { this.height = height; }

    /**
     * Повертає опис поточного стану елемента
     */
    public String getDescription() {
        return String.format("Графічний елемент '%s': Позиція (%d, %d), Розмір [%d x %d]",
                type, x, y, width, height);
    }
    /**
     * Метод заглушка, що імітує малювання елемента
     */
    public void draw() {
        System.out.println("Метод draw(GraphicElement) викликаний для елемента: " + type + " з параметрами x=" + x + ", y=" + y);
    }
}
