public class Main {
    public static void makeBirdFly(Bird bird) {
        bird.fly();
    }

    public static void main(String[] args) {
        // Eagle eagle = new Eagle();
        // Penguin penguin = new Penguin();
        makeBirdFly(new Eagle());
        makeBirdFly(new Penguin());
        Bird penguin =new Penguin();
        penguin.eat();
    }
}
