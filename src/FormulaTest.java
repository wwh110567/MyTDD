import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FormulaTest {
    @Test
    void Formula50() {
        assertEquals(0, Formula1.formula(5, 0));
    }
    @Test
    void Formula05() {
        assertEquals(0, Formula1.formula(0, 5));
    }
    @Test
    void Formula54() {
        assertEquals(10, Formula1.formula(5, 4));
    }
    @Test
    void Formula105() {
        assertEquals(25, Formula1.formula(10, 5));
    }
    @Test
    void Formula83() {
        assertEquals(12, Formula1.formula(8, 3));
    }
    @Test
    void Formula67() {
        assertEquals(21, Formula1.formula(6, 7));
    }
    @Test
    void Formula34() {
        assertEquals(6, Formula1.formula(3, 4));
    }
    @Test
    void Formula00() {
        assertEquals(0, Formula1.formula(0, 0));
    }
    @Test
    void Formula23() {
        assertEquals(3, Formula1.formula(2, 3));
    }
    @Test
    void Formula45() {
        assertEquals(10, Formula1.formula(4, 5));
    }

}