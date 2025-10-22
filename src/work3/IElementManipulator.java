package work3;

/**
 * Виступає компонентом у шаблоні декоратор
 */
public interface IElementManipulator {
    /**
     * Застосовує зміни до графічного елементаx`
     */
    void apply();

    /**
     * Повертає опис елемента після маніпуляції
     */
    String getDescription();
}
