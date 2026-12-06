package components.Dice;

public interface Dice<Die> extends DiceKernel {

    /**
     * Returns the value of the die at pos.
     *
     * @param pos
     * @return die.value()
     */
    int value(int pos);

    /**
     * Rolls the die at pos.
     *
     * @param pos
     * @updates Die at pos
     */
    void roll(int pos);

    /**
     * Die helper object to compartmentalize sides and values.
     *
     */
    public interface Die {
        /**
         * Returns the current value of the die.
         *
         * @return Die.value
         */
        int value();

        /**
         * Returns the number of sides of the die.
         *
         * @return Die.sides
         */
        int sides();

        /**
         * Rolls the die and returns the value.
         * 
         * @return new Die.value
         */
        int roll();
    }
}
