package components.Dice;

import java.util.Random;

public class Die {

    Random DIE = new Random();

    private int numberOfSides;
    private int currentValue;

    public Die(int numberOfSides) {
        this.numberOfSides = numberOfSides;
        this.currentValue = this.DIE.nextInt(numberOfSides) + 1;
    }

    public int roll() {
        this.currentValue = this.DIE.nextInt(this.numberOfSides) + 1;
        return this.currentValue;
    }

    public int value() {
        return this.currentValue;
    }

    public int sides() {
        return this.numberOfSides;
    }

}
