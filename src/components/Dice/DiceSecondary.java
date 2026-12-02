package components.Dice;

import java.util.Iterator;

public abstract class DiceSecondary<T> implements Dice<T> {

    public DiceSecondary() {
    }

    // TODO: implement only the Dice methods + Object methods

    @Override
    public int value(int pos) {
        Iterator<Die> it = this.iterator();
        for (int i = 0; i < pos; i++) {
            it.next();
        }
        return it.next().value();
    }

    @Override
    public void roll(int pos) {
        Iterator<Die> it = this.iterator();
        for (int i = 0; i < pos; i++) {
            it.next();
        }
        it.next().roll();
    }
}
