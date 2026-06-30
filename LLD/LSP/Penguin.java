public class Penguin extends Bird {
    @Override
    public void fly() {
        System.out.println("Penguin cannot really fly.");
    }

    @Override
    public void eat() {
        System.out.println("Penguin is eating.");
    }
}

