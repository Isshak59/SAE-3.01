package main.java.person;

public enum __Stats {
    HEALTH(0),
    DAMAGE(0),
    DEFENSE(0),
    DODGE_CHANCE(0),
    DROP_LUCK(0);

    private double value;

    __Stats(double value) {
        this.value = value;
    }

    public double getValue() {
        return value;
    }

    public void setValue(double value) {
        this.value = value;
    }
}
