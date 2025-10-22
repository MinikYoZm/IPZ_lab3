package work3;

/**
 * Є декоратором у шаблоні декоратор
 */
public abstract class Manipulator implements IElementManipulator {
    protected GraphicElement element;

    /**
     * Приймає об'єкт для декорування
     * @param element Графічний елемент, властивості якого будуть змінюватися
     */
    public Manipulator(GraphicElement element) {
        this.element = element;
    }
    /**
     * Загальна реалізація методу getDescription
     */
    @Override
    public String getDescription() {
        apply();
        return element.getDescription();
    }
}
