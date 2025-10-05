import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class ControlFlowTest {
    private final DeliveryFeeCalculator calculator = new DeliveryFeeCalculator();
    @Test
    @DisplayName("Path1")
    void testPath1() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(0, 0)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Path2")
    void testPath2() {
        double result = calculator.calculateFee(4, 30);
        assertEquals(25, result);
    }
    @Test
    @DisplayName("Path3")
    void testPath3() {
        double result = calculator.calculateFee(4, 100);
        assertEquals(37.5, result);
    }
    @Test
    @DisplayName("Path4")
    void testPath4() {
        double result = calculator.calculateFee(3, 50);
        assertEquals(20, result);
    }
    @Test
    @DisplayName("Path5")
    void testPath5() {
        double result = calculator.calculateFee(3, 100);
        assertEquals(30, result);
    }
}
