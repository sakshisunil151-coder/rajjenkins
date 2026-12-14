package vvce.calc;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppTest {

    App obj = new App();

    @Test
    public void testAddition() {
        assertEquals(15, obj.add(10, 5));
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, obj.sub(10, 5));
    }
}
