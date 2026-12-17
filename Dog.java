public class Dog extends Animal {
    private static int dogCount = 0;

    public Dog(String name) {
        super(name, 500);
        dogCount++;
    }

    @Override
    public void swim(int distance) {
        if (distance <= 10) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance
                    + " м. (лимит: 10 м.)");
        }
    }

    public static int getDogCount() {
        return dogCount;
    }
}
