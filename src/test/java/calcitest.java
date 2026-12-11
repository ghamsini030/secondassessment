import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class calcitest {

    calci c = new calci();

    @Test
    void testAddition() {
        assertEquals(10, c.add(5, 5));
    }

    @Test
    void testSubtraction() {
        assertEquals(5, c.subtract(10, 5));
    }

    @Test
    void testMultiplication() {
        assertEquals(25, c.multiply(5, 5));
    }

    @Test
    void testDivision() {
        assertEquals(5, c.divide(25, 5));
    }

    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> c.divide(10, 0));
    }
}
