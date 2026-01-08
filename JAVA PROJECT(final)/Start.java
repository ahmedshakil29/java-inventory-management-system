public class Start{
    public static void main(String[] arg)
    {
        Car tesla1=new Car(4,4,"BLACK");
        Car tesla2=new Car(4,4,"BLACK");
        tesla1.getCar();
        tesla2.getCar();
        Car tesla3=new Car();
        tesla3.setWheel(10);
        tesla3.setSeat(50);
        tesla3.setColor("Red");
        tesla3.getCar();
    }
}