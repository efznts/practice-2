import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class Task1Test {
    @Test
    public void testZero() {
        assertEquals(1.0, Task1.exp(0, 5), 0.0001);
    }

    @Test
    public void testOne() {
        assertEquals(2.6667, Task1.exp(1, 3), 0.0001);
    }

    @Test
    public void testCloseToMathExp() {
        assertEquals(Math.exp(2), Task1.exp(2, 20), 0.0001);
    }
}
