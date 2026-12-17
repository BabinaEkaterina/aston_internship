public class Animal {
    protected String name;
    protected int runLimit;

    private static int animalCount = 0;

    public Animal(String name, int runLimit) {
        this.name = name;
        this.runLimit = runLimit;
        animalCount++;
    }

    public void run(int distance) {
        if (distance <= runLimit) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance
                    + " м. (лимит: " + runLimit + " м.)");
        }
    }

    public void swim(int distance) {
        System.out.println(name + " проплыл " + distance + " м.");
    }

    public String getName() {
        return name;
    }

    public static int getAnimalCount() {
        return animalCount;
    }
}
