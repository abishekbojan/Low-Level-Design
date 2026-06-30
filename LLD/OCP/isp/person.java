package isp;

public class person implements Eatable,Sleepable,Workable{
    @Override
    public void eat(){
        System.out.println("Person Eating");
    }
    @Override
    public void sleep(){
        System.out.println("Person is sleeping");
    }
    @Override
    public void work(){
        System.out.println("Person is working");
    }
}
