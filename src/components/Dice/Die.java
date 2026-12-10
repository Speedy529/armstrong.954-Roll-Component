package components.Dice;

import java.util.Random;

/**
 * Die helper object that actually does the random calculations.
 */
public class Die {

    /**
     * Private members and universal random object.
     */
    private static Random DIE = new Random();
    private int numberOfSides;
    private int currentValue;

    /**
     * Constructs an unrolled Die helper object with numberOfSides.
     *
     * @param numberOfSides
     *            sides of the die.
     * @updates this.numberOfSides
     * @updates this.currentValue
     * @requires 0 < numberOfSides
     */
    public Die(int numberOfSides) {
        assert 0 < numberOfSides : "Violation of: numberOfSides is positive";
        this.numberOfSides = numberOfSides;
        this.currentValue = 0;
    }

    /**
     * Rolls the die and returns the next randomly generated side.
     *
     * @return this.currentValue
     * @updates this.currentValue
     * @updates Die.DIE
     */
    public int roll() {
        this.currentValue = Die.DIE.nextInt(this.numberOfSides) + 1;
        return this.currentValue;
    }

    /**
     * Returns this.currentValue, rolling the die first if it has not yet been
     * rolled.
     *
     * @return this.currentValue
     * @updates this.currentValue
     * @updates Die.DIE
     */
    public int value() {
        if (this.currentValue == 0) {
            this.roll();
        }
        return this.currentValue;
    }

    /**
     * Returns this.numberOfSides.
     *
     * @return this.numberOfSides
     */
    public int sides() {
        return this.numberOfSides;
    }

}
