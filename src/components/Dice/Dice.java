package components.Dice;

public interface Dice<T> extends DiceKernel {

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
}
