package components.Dice;

import java.util.Random;

import components.standard.Standard;

/**
 * Roll components with primary methods.
 */
public interface DiceKernel extends Standard<Dice<T>>, Iterable<T> {

    Random DICE = new Random();

    void addDie(int sides);

    T removeDie();

    int totalDice();

}
