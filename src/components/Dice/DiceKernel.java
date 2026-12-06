package components.Dice;

import components.standard.Standard;

/**
 * Roll components with primary methods.
 */
public interface DiceKernel extends Standard<Dice<Die>>, Iterable<Dice.Die> {

    /**
     * Adds a die with the specified number of sides to the collection.
     *
     * @param sides
     * @param pos
     */
    void addDie(int sides, int pos);

    /**
     * Remove one die of the specified position from the collection.
     *
     * @requires dieCount(sides) > 0
     * @param pos
     * @return die at pos
     */
    Dice.Die removeDie(int pos);

    /**
     * Returns the amount of dice in the collection.
     *
     * @return numDice
     */
    int totalDice();

}
