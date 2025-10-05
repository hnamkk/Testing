import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DecisionTableTest {
    private final DeliveryFeeCalculator calculator = new DeliveryFeeCalculator();
    @Test
    @DisplayName("Rule1")
    void testRule1() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(0, 0)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }

    @Test
    @DisplayName("Rule2")
    void testRule2() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(0, 501)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }

    @Test
    @DisplayName("Rule3")
    void testRule3() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(0, 25)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }

    @Test
    @DisplayName("Rule4")
    void testRule4() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(0, 250)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Rule5")
    void testRule5() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(51, 0)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Rule6")
    void testRule6() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(51, 501)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Rule7")
    void testRule7() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(51, 25)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Rule8")
    void testRule8() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(51, 250)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Rule9")
    void testRule9() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(1.5, 0)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Rule10")
    void testRule10() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(1.5, 501)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Rule13")
    void testRule13() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(25, 0)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }
    @Test
    @DisplayName("Rule14")
    void testRule14() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.calculateFee(25, 501)
        );
        assertEquals("Đầu vào không hợp lệ.", exception.getMessage());
    }


    // Test Decision Table 2: Fee Calculation

    @Test
    @DisplayName("Rule11")
    void testRule11() {
        double result = calculator.calculateFee(1.5, 25);
        assertEquals(20, result);
    }

    @Test
    @DisplayName("Rule12")
    void testRule12() {
        double result = calculator.calculateFee(1.5, 250);
        assertEquals(30, result);
    }


    @Test
    @DisplayName("Rule15")
    void testRule15() {
        double result = calculator.calculateFee(25, 25);
        assertEquals(130.0, result);
    }

    @Test
    @DisplayName("Rule16")
    void testRule16() {
        double result = calculator.calculateFee(25, 250);
        assertEquals(195.0, result);
    }

}