package components.Dice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Dice component enhanced with some Dungeons and Dragons features.
 *
 */
public class DiceDND extends DiceSecondary {
    /**
     * Sorts each Die in the Dice Collection by Die.value. pos 0 largest.
     */
    private static class ValueSort implements Comparator<Dice.Die> {
        @Override
        public int compare(Die d1, Die d2) {
            return Integer.compare(d2.value(), d1.value());
        }
    }

    /**
     * Die.value Comparator for keepHighLow.
     */
    private static final ValueSort VALUESORT = new ValueSort();
    /**
     * Collection Representation.
     */
    private ArrayList<Die> rep;

    /**
     * Representation Constructor.
     */
    private void createNewRep() {
        this.rep = new ArrayList<Die>();
    }

    /**
     * Public No-Argument Constructor.
     */
    public DiceDND() {
        this.createNewRep();
    }

    @Override
    public final Dice newInstance() {
        try {
            return (Dice) this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError("Invalid construction of type: "
                    + String.valueOf(e.getClass()));
        }
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    @Override
    public final void transferFrom(Dice in) {
        assert in != null : "Violation of: Source is not null";
        assert in != this : "Violation of: Source is not this.";
        assert in instanceof DiceDND : "Violation of: Source is type DiceDND";

        DiceDND out = (DiceDND) in;
        this.rep = out.rep;
        out.clear();
    }

    @Override
    public final void addDie(int sides, int pos) {
        assert 0 < sides : "Violation of: sides is greater than 0";
        assert (0 <= pos) && (pos <= this
                .totalDice()) : "Violation of: pos is in domain of this";
        Die in = new SimpleDie(sides);
        this.rep.add(pos, in);
    }

    @Override
    public final Die removeDie(int pos) {
        assert (0 <= pos) && (pos < this
                .totalDice()) : "Violation of: pos is in domain of this";
        return this.rep.remove(pos);
    }

    @Override
    public final int totalDice() {
        return this.rep.size();
    }

    @Override
    public final Iterator<Die> iterator() {
        return new SimpleIt();
    }

    /**
     * Rolls every die in the Dice collection.
     *
     * @updates all SimpleDie helper objects.
     */
    public final void rollAll() {
        Iterator<Die> it = this.rep.iterator();
        while (it.hasNext()) {
            it.next().roll();
        }
    }

    /**
     * Returns the current value of the Dice collection.
     *
     * @return sum of Die.value
     */
    public final int currentValue() {
        Iterator<Die> it = this.rep.iterator();
        int result = 0;
        while (it.hasNext()) {
            result += it.next().value();
        }
        return result;
    }

    /**
     * Adds multiple dice to the collection at the same time.
     *
     * @param numDice
     *            number of dice to add
     * @param sides
     *            sides of dice to add
     * @requires 0 <= numDice, 0 < sides
     */
    public final void addDice(int numDice, int sides) {
        assert 0 <= numDice : "Violation of: numDice is not negative.";
        assert 0 < sides : "Violation of: sides is greater than 0.";
        for (int i = 0; i < numDice; i++) {
            Die in = new SimpleDie(sides);
            this.rep.add(in);
        }
    }

    /**
     * Returns the highest (if positive) or lowest (if negative) dice values.
     *
     * @param numDice
     *            Number of dice to keep
     * @param highLow
     *            Top (If positive) or Bottom (If negative) dice
     * @return if highLow == 0, 0 else if highLow > 0, top numDice values else
     *         bottom numDice values
     */
    public final int keepHighLow(int numDice, int highLow) {
        ArrayList<Die> temp = (ArrayList<Die>) this.rep.clone();
        temp.sort(VALUESORT);
        int result = 0;
        int totalDice = this.totalDice();
        if (highLow != 0) {
            if (highLow < 0) {
                for (int i = 1; i <= numDice && i <= totalDice; i++) {
                    result += this.rep.get(totalDice - i).value();
                }
            } else {
                for (int i = 0; i < numDice && i < totalDice; i++) {
                    result += this.rep.get(i).value();
                }
            }
        }
        return result;
    }

    /**
     * Returns all but the highest (if positive) or lowest (if negatve) dice
     * values.
     *
     * @param numDice
     *            Number of dice to ignore
     * @param highLow
     *            Top (If positive) or Bottom (If negative) dice
     * @return if highLow == 0, this.currentValue() else if highLow > 0,
     *         this.currentValue() - top numDice values else this.currentValue()
     *         - bottom numDice values
     */
    public final int dropHighLow(int numDice, int highLow) {
        ArrayList<Die> temp = (ArrayList<Die>) this.rep.clone();
        temp.sort(VALUESORT);
        int result = this.currentValue();
        int totalDice = this.totalDice();
        if (highLow != 0) {
            if (highLow < 0) {
                for (int i = 1; i <= numDice && i <= totalDice; i++) {
                    result -= temp.get(totalDice - i).value();
                }
            } else {
                for (int i = 0; i < numDice && i < totalDice; i++) {
                    result -= temp.get(i).value();
                }
            }
        }
        return result;
    }

    /**
     * Creates a new character, a size 6 int array of rolled stats.
     *
     * @return int[STR,CON,DEX,WIS,INT,CHA] (6 ints 3-18).
     */
    public static final int[] newCharacter() {
        int[] stats = new int[6];
        DiceDND charGen = new DiceDND();
        charGen.addDice(4, 6);
        for (int i = 0; i < 6; i++) {
            charGen.rollAll();
            stats[i] = charGen.dropHighLow(1, -1);
        }
        return stats;
    }

    /**
     * Simple iterator implementation.
     */
    private final class SimpleIt implements Iterator<Die> {
        private final Iterator<Die> it;

        private SimpleIt() {
            this.it = DiceDND.this.rep.iterator();
        }

        @Override
        public boolean hasNext() {
            return this.it.hasNext();
        }

        @Override
        public Die next() {
            assert this.hasNext() : "Violation of: this.hasNext";
            if (!this.hasNext()) {
                throw new NoSuchElementException();
            } else {
                return this.it.next();
            }
        }

        @Override
        public void remove() {
            throw new UnsupportedOperationException("Remove is not supported");
        }
    }
}
