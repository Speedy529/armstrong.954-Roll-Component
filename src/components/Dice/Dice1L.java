package components.Dice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Thin implementation of enhanced methods on ArrayList.
 *
 */
public class Dice1L extends DiceSecondary {
    /**
     * Private member.
     */
    private ArrayList<Die> rep;

    /**
     * No-argument rep constructor.
     */
    private void createNewRep() {
        this.rep = new ArrayList<Die>();
    }

    /**
     * Public No-Argument constructor.
     *
     */
    public Dice1L() {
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
        assert in instanceof Dice1L : "Violation of: Source is type Dice1";

        Dice1L out = (Dice1L) in;
        this.rep = out.rep;
        out.clear();
    }

    @Override
    public final void addDie(int sides, int pos) {
        assert 0 < sides : "Violation of: sides is greater than 0";
        assert (0 <= pos) && (pos < this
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

    @Override
    public final Iterator<Die> iterator() {
        return new SimpleIt();
    }

    /**
     * Simple implementation of iterator.
     */
    private final class SimpleIt implements Iterator<Die> {
        private final Iterator<Die> it;

        private SimpleIt() {
            this.it = Dice1L.this.rep.iterator();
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
