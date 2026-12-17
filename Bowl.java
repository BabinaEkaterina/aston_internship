public class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = food;
    }

    public int getFood() {
        return food;
    }

    public void addFood(int amount) {
        if (amount <= 0) {
            System.out.println("Количество еды должно быть больше нуля!");
        } else {
            food += amount;
            System.out.println("В миску добавлено " + amount + " еды. Теперь в миске: " + food + ".");
        }
    }

    public boolean decreaseFood(int amount) {
        if (amount > food) {
            return false;
        }
        food -= amount;
        return true;
    }
}
