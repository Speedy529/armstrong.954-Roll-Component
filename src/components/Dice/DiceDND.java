package components.Dice;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class DiceDND extends DiceSecondary {

    private static class ValueSort implements Comparator<Dice.Die> {
        @Override
        public int compare(Die d1, Die d2) {
            return Integer.compare(d1.value(), d2.value());
        }
    }

    private static final ValueSort VALUESORT = new ValueSort();

    private List<Die> rep;

    private void createNewRep() {
        this.rep = new ArrayList<Die>();
    }

    public DiceDND() {
        this.createNewRep();
    }

    //TODO: Test Functionality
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
        Die in = new SimpleDie(sides);
        this.rep.add(pos, in);
    }

    @Override
    public final Die removeDie(int pos) {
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

    public final void rollAll() {
        Iterator<Die> it = this.rep.iterator();
        while (it.hasNext()) {
            it.next().roll();
        }
    }

    public final int currentValue() {
        Iterator<Die> it = this.rep.iterator();
        int result = 0;
        while (it.hasNext()) {
            result += it.next().value();
        }
        return result;
    }

    public final void addDice(int numDice, int sides) {
        for (int i = 0; i < numDice; i++) {
            Die in = new SimpleDie(sides);
            this.rep.add(in);
        }
    }

    public final int keepHighLow(int numDice, int highLow) {
        this.rep.sort(VALUESORT);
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

    public final int dropHighLow(int numDice, int highLow) {
        this.rep.sort(VALUESORT);
        int result = this.currentValue();
        int totalDice = this.totalDice();
        if (highLow != 0) {
            if (highLow < 0) {
                for (int i = 1; i <= numDice && i <= totalDice; i++) {
                    result -= this.rep.get(totalDice - i).value();
                }
            } else {
                for (int i = 0; i < numDice && i < totalDice; i++) {
                    result -= this.rep.get(i).value();
                }
            }
        }
        return result;
    }

    public final int[] newCharacter() {
        int[] stats = new int[6];
        DiceDND charGen = new DiceDND();
        charGen.addDice(4, 6);
        for (int i = 0; i < 6; i++) {
            charGen.rollAll();
            stats[i] = charGen.dropHighLow(1, -1);
        }
        return stats;
    }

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
            if (this.hasNext()) {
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