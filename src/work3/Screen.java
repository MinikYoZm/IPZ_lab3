package work3;

/**
 * Допоміжний клас для логіку перетворення координат
 */
public class Screen {
    private final int width;
    private final int height;

    public Screen(int width, int height) {
        this.width = width;
        this.height = height;
    }

    /**
     * Перетворює точку з декартової системи координат (центр в 0,0)
     * в екранну (центр в лівому верхньому куті, вісь Y інвертована)
     */
    public Point toScreenCoords(Point cartesianPoint) {
        int screenX = (this.width / 2) + cartesianPoint.x;
        int screenY = (this.height / 2) - cartesianPoint.y; // інверсія осі у
        return new Point(screenX, screenY);
    }
}