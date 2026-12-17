public class Main {
    public static void main(String[] args) {

        // ==== демо бега и плавания ====
        Animal[] animals = {
                new Cat("Мурзик"),
                new Dog("Бобик")
        };

        for (Animal a : animals) {
            a.run(150);
            a.swim(5);
        }

        // ==== счётчики ====
        System.out.println("Создано животных: " + Animal.getAnimalCount());
        System.out.println("Из них котов: " + Cat.getCatCount());
        System.out.println("Из них собак: " + Dog.getDogCount());
        System.out.println();

        // ==== коты и миска ====
        Cat[] cats = { new Cat("Барсик"), new Cat("Мурка"), new Cat("Тишка") };
        Bowl bowl = new Bowl(30);

        for (Cat c : cats) {
            c.eat(bowl, 15);
        }

        for (Cat c : cats) {
            if (c.isSatiety()) {
                System.out.println(c.getName() + " — сыт");
            } else {
                System.out.println(c.getName() + " — голоден");
            }
        }

        // ==== добавляем еду и докармливаем ====
        bowl.addFood(20);
        cats[2].eat(bowl, 15);
        System.out.println(cats[2].getName() + " — сыт: " + cats[2].isSatiety());
    }

}
