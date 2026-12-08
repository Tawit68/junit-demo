import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RectangleTest {

    @Test
    public void testCalculateArea() {
        Rectangle rect = new Rectangle(5, 10);

        assertEquals(50.0, rect.calculateArea());
    }

    @Test
    public void testCalculateAreaWithDecimal() {
        Rectangle rect = new Rectangle(2.5, 4);

        assertEquals(10.0, rect.calculateArea());
    }

    @Test
    public void testCalculateAreaWithZero() {
        Rectangle rect = new Rectangle(0, 10);

        assertEquals(0.0, rect.calculateArea());
    }

    @Test
    public void testCalculateAreaWithEqualSides() {
        Rectangle rect = new Rectangle(5, 5);

        assertEquals(25.0, rect.calculateArea());
    }
}