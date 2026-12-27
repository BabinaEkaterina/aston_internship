public class Main {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5, "Жёлтый", "Красный"),
                new Rectangle(4, 6, "Зелёный", "Синий"),
                new Triangle(3, 4, 5, "Белый", "Чёрный")
        };

        for (Shape s : shapes) {
            s.printInfo();
        }
    }
}
