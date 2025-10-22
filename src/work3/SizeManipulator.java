package work3;

/**
 * Конкретний декоратор 2
 */
public class SizeManipulator extends Manipulator {
    /**
     * Нова ширина
     */
    private int newWidth;

    /**
     * Нова висота
     */
    private int newHeight;

    /**
     * Маніпулятор розміру
     *
     * @param element   Елемент, розмір якого потрібно змінити
     * @param newWidth  Нова ширина
     * @param newHeight Нова висота
     */
    public SizeManipulator(GraphicElement element, int newWidth, int newHeight) {
        super(element);
        this.newWidth = newWidth;
        this.newHeight = newHeight;
    }

    /**
     * Застосовує зміну розміру до елемента
     */
    @Override
    public void apply() {
        System.out.println("Метод apply(SizeManipulator) викликаний з параметрами newWidth=" + newWidth + ", newHeight=" + newHeight);
        element.setWidth(newWidth);
        element.setHeight(newHeight);
    }
}
