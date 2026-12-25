import java.util.ArrayList;
import java.util.List;

// ===== Задание 1: класс Товар =====

class Product {
    // поля класса — это «характеристики» каждого товара
    private String name;              // название
    private String productionDate;    // дата производства
    private String manufacturer;      // производитель
    private String country;           // страна происхождения
    private int price;                // цена
    private boolean isBooked;         // состояние бронирования покупателем

    // конструктор — заполняет все поля при создании объекта
    public Product(String name, String productionDate, String manufacturer,
                   String country, int price, boolean isBooked) {
        this.name = name;
        this.productionDate = productionDate;
        this.manufacturer = manufacturer;
        this.country = country;
        this.price = price;
        this.isBooked = isBooked;
    }

    // метод выводит информацию о товаре в консоль
    public void printInfo() {
        System.out.println("Название: " + name);
        System.out.println("Дата производства: " + productionDate);
        System.out.println("Производитель: " + manufacturer);
        System.out.println("Страна происхождения: " + country);
        System.out.println("Цена: " + price + " руб.");
        System.out.println("Забронирован покупателем: " + (isBooked ? "да" : "нет"));
        System.out.println("-----------------------------");
    }
}

// ===== Задание 3: класс Парк с внутренним классом =====

class Park {
    private String name;                       // название парка
    private List<Attraction> attractions;      // список аттракционов

    public Park(String name) {
        this.name = name;
        this.attractions = new ArrayList<>();
    }

    // внутренний класс — хранит данные об одном аттракционе
    public class Attraction {
        private String name;          // название аттракциона
        private String workingTime;   // время работы
        private int price;            // стоимость

        public Attraction(String name, String workingTime, int price) {
            this.name = name;
            this.workingTime = workingTime;
            this.price = price;
        }

        // печатаем информацию об одном аттракционе
        public void printInfo() {
            System.out.println("Аттракцион: " + name);
            System.out.println("Время работы: " + workingTime);
            System.out.println("Стоимость: " + price + " руб.");
            System.out.println("-----------------------------");
        }
    }

    // метод добавляет аттракцион в парк
    public void addAttraction(String name, String workingTime, int price) {
        attractions.add(new Attraction(name, workingTime, price));
    }

    // метод печатает список всех аттракционов парка
    public void printAttractions() {
        System.out.println("Парк \"" + name + "\". Аттракционы:");
        for (Attraction a : attractions) {
            a.printInfo();
        }
    }
}

public class Main {
    public static void main(String[] args) {

        // ===== Задание 2: массив из 5 товаров =====

        // вначале объявляем массив объектов
        Product[] productsArray = new Product[5];

        // потом для каждой ячейки массива задаём объект
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Корея", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.09.2024", "Apple Inc.", "США", 7990, false);
        productsArray[2] = new Product("Чайник Bosch", "03.03.2023", "Bosch", "Германия", 3450, true);
        productsArray[3] = new Product("Ноутбук Lenovo IdeaPad", "10.10.2024", "Lenovo", "Китай", 42990, false);
        productsArray[4] = new Product("Кроссовки Adidas", "20.05.2025", "Adidas", "Вьетнам", 7990, true);

        // печатаем информацию о каждом товаре
        for (Product p : productsArray) {
            p.printInfo();
        }

        // ===== Задание 3: парк с аттракционами =====

        Park park = new Park("Парк Горького");

        // создаём аттракционы через внутренний класс и добавляем в парк
        park.addAttraction("Колесо обозрения", "10:00 - 22:00", 500);
        park.addAttraction("Американские горки", "11:00 - 20:00", 350);
        park.addAttraction("Карусель", "09:00 - 21:00", 150);

        park.printAttractions();
    }
}