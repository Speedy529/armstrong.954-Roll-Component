package components.Dice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

import components.Dice.Dice.Die;

public class Dice1<Die> extends DiceSecondary<Die> {

    private List<Die> rep;

    private void createNewRep() {
        this.rep = new ArrayList<Die>();
    }

    public Dice1() {
        this.createNewRep();
    }

    //TODO: Test Functionality
    @Override
    public final Dice<Die> newInstance() {
        /**
         * try { return (Dice<SimpleDie>) this.getClass().getConstructor()
         * .newInstance(); } catch (ReflectiveOperationException e) { throw new
         * AssertionError("Invalid construction of type: " +
         * String.valueOf(this.getClass())); }
         */
        return new Dice1<Die>();
    }

    @Override
    public final void clear() {
        this.createNewRep();
    }

    public final void transferFrom(Dice<Die> in) {
        assert in != null : "Violation of: Source is not null";
        assert in != this : "Violation of: Source is not this.";
        assert in instanceof Dice1 : "Violation of: Source is type Dice1";

        Dice1<Die> out = (Dice1<Die>) in;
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

    private final class SimpleIt implements Iterator<Die> {
        private final Iterator<Die> it;

        private SimpleIt() {
            this.it = Dice1.this.rep.iterator();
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
