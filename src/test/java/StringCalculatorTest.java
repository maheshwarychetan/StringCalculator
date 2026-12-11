import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class StringCalculatorTest {

    @Test
    void shouldReturnZeroForEmptyString() {
        // 1. ARRANGE: Jis class ko test karna hai, uska object aur input ready karo
        StringCalculator calculator = new StringCalculator();
        String input = "";

        // 2. ACT: Actual method call karo jiska behavior check karna hai
        int result = calculator.add(input);

        // 3. ASSERT: Verify karo ki output wahi aaya hai jo expected tha
        assertEquals(0, result);
    }
    @Test
    void shouldReturnNumberForSingleNumberInput() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(1, calculator.add("1"));
    }
    @Test
    void shouldReturnSumOfTwoCommaSeparatedNumbers() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(3, calculator.add("1,2"));
    }
    @Test
    void shouldReturnSumOfMultipleCommaSeparatedNumbers() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(10, calculator.add("1,2,3,4"));
    }
    @Test
    void shouldHandleNewlinesBetweenNumbers() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(6, calculator.add("1\n2,3"));
    }
    @Test
    void shouldSupportCustomDelimiter() {
        StringCalculator calculator = new StringCalculator();
        assertEquals(3, calculator.add("//;\n1;2"));
    }
    @Test
    void shouldThrowExceptionForNegativeNumbers() {
        StringCalculator calculator = new StringCalculator();
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.add("1,-2,-5")
        );
        assertEquals("Negatives not allowed: -2, -5", exception.getMessage());
    }
}