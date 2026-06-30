package LLD.LSD;

public class Main {
    public static void main(String[] args) {
        Object obj = "Messi";
        System.out.println(obj);
        System.out.println(obj.hashCode());
        System.out.println(obj.hashCode()%6);
    }
}
