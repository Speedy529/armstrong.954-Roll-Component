package components.Roll;

import java.util.Random;

import components.standard.Standard;

/**
 * Roll components with primary methods.
 */
public interface RollKernel extends Standard<Roll> {

    Random DICE = new Random();

    void addDie(int sides);

    int removeDie();

    int totalDice();

}
