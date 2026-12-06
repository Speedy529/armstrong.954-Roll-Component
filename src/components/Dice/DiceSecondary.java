package components.Dice;

import java.util.Iterator;
import java.util.Random;

import components.Dice.Dice.Die;

public abstract class DiceSecondary<Die> implements Dice<Die> {

    public DiceSecondary() {
    }

    // TODO: implement only the Dice methods + Object methods

    @Override
    public int value(int pos) {
        Iterator<Dice.Die> it = this.iterator();
        for (int i = 0; i < pos; i++) {
            it.next();
        }
        return it.next().value();
    }

    @Override
    public void roll(int pos) {
        Iterator<Dice.Die> it = this.iterator();
        for (int i = 0; i < pos; i++) {
            it.next();
        }
        it.next().roll();
    }

    @Override
    public boolean equals(Object in) {
        boolean eq = false;
        if (in != null && in instanceof Dice) {
            Dice<Die> inTested = (Dice<Die>) in;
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

    class SimpleDie implements Dice.Die {

        private Random Die = new Random();
        private int numberOfSides;
        private int currentValue;

        public SimpleDie(int numberOfSides) {
            this.numberOfSides = numberOfSides;
            this.currentValue = 0;
        }

        @Override
        public int roll() {
            this.currentValue = this.Die.nextInt(this.numberOfSides) + 1;
            return this.currentValue;
        }

        @Override
        public int value() {
            if (this.currentValue == 0) {
                this.roll();
            }
            return this.value();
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
