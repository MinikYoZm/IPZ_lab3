package work3;

/**
 * Головний клас для демонстрації роботи реалізованих шаблонів проектування
 * Цей клас об'єднує приклади для Завдання 1 (Декоратор) та Завдання 2 (Адаптер)
 */
public class Main {

    public static void main(String[] args) {
        demonstrateDecoratorPattern();

        demonstrateAdapterPattern();
    }

    /**
     * Метод, що демонструє роботу шаблону декоратор
     */
    private static void demonstrateDecoratorPattern() {
        System.out.println("ЗАВДАННЯ 1: ДЕМОНСТРАЦІЯ ШАБЛОНУ ДЕКОРАТОР");

        GraphicElement rectangle = new GraphicElement("Прямокутник", 10, 20, 100, 50);
        System.out.println("\n1. Початковий стан об'єкта:");
        System.out.println(rectangle.getDescription());

        System.out.println("\n2. Застосування PositionManipulator:");
        IElementManipulator positionMover = new PositionManipulator(rectangle, 15, 25);
        System.out.println("Результат: " + positionMover.getDescription());

        System.out.println("\n3. Застосування SizeManipulator:");
        IElementManipulator sizeChanger = new SizeManipulator(rectangle, 120, 60);
        System.out.println("Результат: " + sizeChanger.getDescription());

        System.out.println("\n4. Застосування двох декораторів на об'єкті 'Коло':");
        GraphicElement circle = new GraphicElement("Коло", 200, 200, 80, 80);
        System.out.println("Початковий стан: " + circle.getDescription());

        IElementManipulator circleMover = new PositionManipulator(circle, 250, 220);
        circleMover.apply();

        IElementManipulator circleResizer = new SizeManipulator(circle, 95, 95);
        circleResizer.apply();
        System.out.println("Кінцевий стан: " + circle.getDescription());
    }

    /**
     * Метод, що демонструє роботу шаблону адаптер
     */
    private static void demonstrateAdapterPattern() {
        System.out.println("ЗАВДАННЯ 2: ДЕМОНСТРАЦІЯ ШАБЛОНУ АДАПТЕР");

        Screen screen = new Screen(800, 600);

        System.out.println("\n1. Використання класу Line:");
        Line line = new Line(new Point(10, 10), new Point(150, 150));
        line.draw();

        System.out.println("\n2. Використання Rectangle (Adapter):");
        Rectangle rectangleAdapter = new Rectangle(new Point(0, 0), 200, 100, screen);

        //адаптер перетворює їх і викликає методи Line
        rectangleAdapter.draw();
    }
}