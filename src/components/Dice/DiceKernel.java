package components.Dice;

import components.standard.Standard;

/**
 * Roll components with primary methods.
 */
public interface DiceKernel extends Standard<Dice>, Iterable<Dice.Die> {

    /**
     * Adds a die with the specified number of sides to the collection.
     *
     * @param sides
     * @param pos
     * @requires 0 < sides < Integer.MAX_VALUE
     * @requires 0 <= pos <= this.totalDice
     */
    void addDie(int sides, int pos);

    /**
     * Remove one die of the specified position from the collection.
     *
     * @requires dieCount(sides) > 0
     * @param pos
     * @return die at pos
     * @requires 0 <= pos < this.totalDice
     */
    Dice.Die removeDie(int pos);

    /**
     * Returns the amount of dice in the collection.
     *
     * @return numDice
     * @requires this != null
     */
    int totalDice();

}
