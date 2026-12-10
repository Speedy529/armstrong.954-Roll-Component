package components.Dice;

import static org.junit.Assert.assertEquals;

import org.junit.Test;

public class DiceDNDTesting {

    @Test
    public void constructorDiceTest() {
        DiceDND test = new DiceDND();
        DiceDND test2 = new DiceDND();

        assertEquals(test, test2);
    }

    @Test
    public void newInstanceBlankTest() {
        DiceDND test = new DiceDND();
        Dice test2 = test.newInstance();

        assertEquals(test, test2);
    }

    @Test
    public void newInstanceFilledTest() {
        DiceDND test = new DiceDND();
        test.addDice(4, 6);
        test.rollAll();
        Dice test2 = test.newInstance();
        DiceDND test3 = new DiceDND();
        assertEquals(test2, test3);

    }

    @Test
    public void clearBlankTest() {
        DiceDND test = new DiceDND();
        DiceDND test2 = new DiceDND();
        test.clear();
        assertEquals(test, test2);
    }

    @Test
    public void clearFullTest() {
        DiceDND test = new DiceDND();
        test.addDice(4, 6);
        test.rollAll();
        Dice test2 = new DiceDND();
        test.clear();
        assertEquals(test, test2);
    }

    @Test
    public void transferFromBlankTest() {
        DiceDND test = new DiceDND();
        DiceDND test2 = new DiceDND();
        test2.transferFrom(test);
        assertEquals(test, test2);
    }

    @Test
    public void transferFromFullTest() {
        DiceDND test = new DiceDND();
        test.addDie(6, 0);
        DiceDND test2 = new DiceDND();
        test2.transferFrom(test);
        assertEquals(test, new DiceDND());
        assertEquals(test2.totalDice(), 1);
    }

    @Test
    public void addDieEmptyTest() {
        DiceDND test = new DiceDND();
        test.addDie(6, 0);
        assertEquals(test.totalDice(), 1);
        assertEquals(0 < test.value(0), test.value(0) < 7);
    }

    @Test
    public void addDieFullTest() {
        DiceDND test = new DiceDND();
        test.addDice(2, 6);
        test.addDie(6, 0);
        assertEquals(test.totalDice(), 3);
        assertEquals(0 < test.value(0), test.value(0) < 7);
    }

    @Test
    public void removeDieTest() {
        DiceDND test = new DiceDND();
        test.addDice(2, 6);
        Dice.Die test2 = test.removeDie(0);
        assertEquals(test2.sides(), 6);
        assertEquals(0 < test2.value(), test2.value() < 7);
    }

    @Test
    public void totalDiceEmptyTest() {
        DiceDND test = new DiceDND();
        assertEquals(test.totalDice(), 0);
    }

    @Test
    public void totalDiceFullTest() {
        DiceDND test = new DiceDND();
        test.addDie(6, 0);
        assertEquals(test.totalDice(), 1);
    }

    @Test
    public void rollAllEmptyTest() {
        DiceDND test = new DiceDND();
        test.rollAll();
    }

    @Test
    public void rollAllFullTest() {
        DiceDND test = new DiceDND();
        test.addDice(6, 6);
        test.rollAll();
    }

    @Test
    public void currentValueEmptyTest() {
        DiceDND test = new DiceDND();
        assertEquals(test.currentValue(), 0);
    }

    @Test
    public void currentValueFullTest() {
        DiceDND test = new DiceDND();
        test.addDice(6, 6);
        assertEquals(6 <= test.currentValue(), test.currentValue() <= 36);
    }

    @Test
    public void keepHighTest() {
        DiceDND test = new DiceDND();
        test.addDice(6, 10);
        int max = 0;
        for (int i = 0; i < test.totalDice(); i++) {
            if (test.value(i) > max) {
                max = test.value(i);
            }
        }
        boolean breaks = true;
        assertEquals(test.keepHighLow(1, 1), max);
    }

    @Test
    public void keepLowTest() {
        DiceDND test = new DiceDND();
        test.addDice(6, 10);
        int min = 11;
        for (int i = 0; i < test.totalDice(); i++) {
            if (test.value(i) < min) {
                min = test.value(i);
            }
        }
        assertEquals(test.keepHighLow(1, -1), min);
    }

    @Test
    public void dropHighTest() {
        DiceDND test = new DiceDND();
        test.addDice(6, 10);
        int max = 0;
        for (int i = 0; i < test.totalDice(); i++) {
            if (test.value(i) > max) {
                max = test.value(i);
            }
        }
        boolean breaks = true;
        assertEquals(test.dropHighLow(1, 1), test.currentValue() - max);
    }

    @Test
    public void dropLowTest() {
        DiceDND test = new DiceDND();
        test.addDice(6, 10);
        int min = 11;
        for (int i = 0; i < test.totalDice(); i++) {
            if (test.value(i) < min) {
                min = test.value(i);
            }
        }
        boolean breaks = true;
        assertEquals(test.dropHighLow(1, -1), test.currentValue() - min);
    }

    @Test
    public void newCharacterTest() {
        int[] test = DiceDND.newCharacter();
        for (int i = 0; i < 6; i++) {
            assertEquals(3 <= test[i], test[i] <= 18);
        }

    }
}
