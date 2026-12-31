import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class addTest {

    add add_var = new add();

    @Test
    public void testAdd1() {
        assertEquals(5, add_var.addnumbers(2, 3));
    }

    @Test
    public void testAdd2() {
        assertEquals(10, add_var.addnumbers(5, 5));
    }

    @Test
    public void testAdd3() {
        assertEquals(0, add_var.addnumbers(0, 0));
    }
}