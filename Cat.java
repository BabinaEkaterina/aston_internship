public class Cat extends Animal {
    private static int catCount = 0;
    private boolean satiety = false;

    public Cat(String name) {
        super(name, 200);
        catCount++;
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.decreaseFood(amount)) {
            satiety = true;
            System.out.println(name + " поел " + amount + " еды и наелся.");
        } else {
            System.out.println(name + ": в миске только " + bowl.getFood()
                    + " еды, этого мало — кот не стал есть.");
        }
    }

    public boolean isSatiety() {
        return satiety;
    }

    public static int getCatCount() {
        return catCount;
    }
}
