package work3;

/**
 * Конкретний декоратор 1
 */
public class PositionManipulator extends Manipulator {
    /**
     * новий х
     */
    private int newX;
    /**
     * новий у
     */
    private int newY;

    /**
     * Маніпулятор позиції
     * @param element Елемент, який потрібно перемістити
     * @param newX Нова координата X
     * @param newY Нова координата Y
     */
    public PositionManipulator(GraphicElement element, int newX, int newY) {
        super(element);
        this.newX = newX;
        this.newY = newY;
    }

    /**
     * Застосовує зміну позиції до елемента
     */
    @Override
    public void apply() {
        System.out.println("Метод apply(PositionManipulator) викликаний з параметрами newX=" + newX + ", newY=" + newY);
        element.setX(newX);
        element.setY(newY);
    }
}

