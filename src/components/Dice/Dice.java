package components.Dice;

public interface Dice<T> extends DiceKernel {

    int value(int pos);

    void reroll(int pos);
}
