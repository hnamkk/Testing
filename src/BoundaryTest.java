import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BoundaryTest {
    private final DeliveryFeeCalculator calculator = new DeliveryFeeCalculator();
    @Test
    @DisplayName("Weight_Min")
    void testWeight_Min() {
        double result = calculator.calculateFee(0.1, 250.0);
        assertEquals(30, result);
    }

    @Test
    @DisplayName("Weight_MinPlus")
    void testWeight_MinPlus() {
        double result = calculator.calculateFee(0.2, 250.0);
        assertEquals(30, result);
    }

    @Test
    @DisplayName("Nom")
    void testNom() {
        double result = calculator.calculateFee(25, 250.0);
        assertEquals(195, result);
    }

    @Test
    @DisplayName("Weight_MaxMinus")
    void testWeight_MaxMinus() {
        double result = calculator.calculateFee(49.9, 250.0);
        assertEquals(382.5, result);
    }

    @Test
    @DisplayName("Weight_Max")
    void testWeight_Max() {
        double result = calculator.calculateFee(49.9, 250.0);
        assertEquals(382.5, result);
    }

    @Test
    @DisplayName("Distance_Min")
    void testDistance_Min() {
        double result = calculator.calculateFee(25.0, 0.5);
        assertEquals(130, result);
    }

    @Test
    @DisplayName("Distance_MinPlus")
    void testDistance_MinPlus() {
        double result = calculator.calculateFee(25.0, 0.6);
        assertEquals(130, result);
    }


    @Test
    @DisplayName("Distance_Max")
    void testDistance_MaxMinus() {
        double result = calculator.calculateFee(25.0, 499.9);
        assertEquals(195, result);
    }

    @Test
    @DisplayName("Distance_Max")
    void testDistance_Max() {
        double result = calculator.calculateFee(25.0, 500.0);
        assertEquals(195, result);
    }
}