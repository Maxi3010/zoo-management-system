public class Dolphin extends Animal implements Eat, Swim {

    private String color;
    private int swimmingSpeed;

    public Dolphin() {
        super("Dolphin");
    }

    // -- Eat Interface Methods --
    @Override
    public void eatingFood() {
        System.out.println("Dolphin: I am eating delicious fish.");
    }

    @Override
    public void eatingCompleted() {
        System.out.println("Dolphin: I have finished eating fish.");
    }

    // -- Swim Interface Method --
    @Override
    public void swimming() {
        System.out.println("Dolphin: I am swimming at the speed " + swimmingSpeed + " nautical miles per hour");
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getSwimmingSpeed() {
        return swimmingSpeed;
    }

    public void setSwimmingSpeed(int swimmingSpeed) {
        this.swimmingSpeed = swimmingSpeed;
    }
}