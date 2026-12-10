package components.Dice;

import java.util.Iterator;
import java.util.Random;

/**
 * DiceKernel component with enhanced methods.
 */
public abstract class DiceSecondary implements Dice {

    /**
     * No-argument constructor.
     */
    public DiceSecondary() {
    }

    /**
     * Returns the value of the die at pos by iterating through the collection
     * front to back.
     *
     * @param pos
     *            position of the die.
     * @requires 0 <= pos < this.totalDice
     */
    @Override
    public int value(int pos) {
        assert (0 <= pos) && (pos < this
                .totalDice()) : "Violation of: pos is within bounds";
        Iterator<Dice.Die> it = this.iterator();
        for (int i = 0; i < pos; i++) {
            it.next();
        }
        return it.next().value();
    }

    /**
     * Rolls the die at pos by iterating through the collection front to back.
     *
     * @param pos
     *            position of the die.
     * @requires 0 <= pos < this.totalDice
     */
    @Override
    public void roll(int pos) {
        assert (0 <= pos) && (pos < this
                .totalDice()) : "Violation of: pos is within bounds";
        Iterator<Dice.Die> it = this.iterator();
        for (int i = 0; i < pos; i++) {
            it.next();
        }
        it.next().roll();
    }

    /**
     * Equals measured from front to back, checking that sides and current value
     * of all dice are equal and that there are the same amount of dice.
     *
     */
    @Override
    public boolean equals(Object in) {
        boolean eq = false;
        if (in != null && in instanceof Dice) {
            Dice inTested = (Dice) in;
            Iterator<Die> thisIt = this.iterator();
            Iterator<Die> inIt = inTested.iterator();
            eq = this.totalDice() == inTested.totalDice();
            while (thisIt.hasNext() && eq) {
                eq = thisIt.next().value() == inIt.next().value();
            }
        }
        return eq;
    }

    /**
     * Similiar ish to String's hashCode.
     *
     */
    @Override
    public int hashCode() {
        int hash = 0;
        int die = 1;
        Iterator<Die> it = this.iterator();
        int totalDice = this.totalDice();
        while (it.hasNext()) {
            hash += it.next().hashCode() ^ (totalDice - die);
        }
        return hash;
    }

    /**
     * Die object that actually does the functions.
     */
    class SimpleDie implements Dice.Die {
        /**
         * Private members.
         */
        private static Random DIE = new Random();
        private int numberOfSides;
        private int currentValue;

        /**
         * Makes an unrolled die with numberOfSides.
         *
         * @param numberOfSides
         *            Sides of the die to construct
         * @requires 0 < numberOfSides < Integer.MAX_VALUE
         */
        SimpleDie(int numberOfSides) {
            this.numberOfSides = numberOfSides;
            this.currentValue = 0;
        }

        @Override
        public int roll() {
            this.currentValue = SimpleDie.DIE.nextInt(this.numberOfSides) + 1;
            return this.currentValue;
        }

        @Override
        public int value() {
            if (this.currentValue == 0) {
                this.roll();
            }
            return this.currentValue;
        }

        @Override
        public int sides() {
            return this.numberOfSides;
        }

        @Override
        public boolean equals(Object in) {
            boolean eq = false;
            if (in != null && in instanceof Dice.Die) {
                Dice.Die inTested = (Dice.Die) in;
                eq = (inTested.sides() == this.numberOfSides)
                        && inTested.value() == this.currentValue;
            }
            return eq;
        }

        @Override
        public String toString() {
            return "S/V:" + this.numberOfSides + "/" + this.currentValue;
        }

        @Override
        public int hashCode() {
            return this.toString().hashCode();
        }
    }
}
