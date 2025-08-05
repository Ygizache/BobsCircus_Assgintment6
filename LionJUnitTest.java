import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class LionJUnitTest {

    private Lion lion1;
    private Lion lion2;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    @BeforeEach
    public void setUp() {
        lion1 = new Lion("Simba", 5, "Lion", "Golden");
        lion2 = new Lion("King", 8, "Lion", "White");
    }
	
    @Test
    //testConstructor()
    public void testConstructor() {
        assertEquals("Simba", lion1.getName());
        assertEquals(5, lion1.getAge());
    }

    @Test
    //testMove()
    public void testMove() {
        lion1.move();
        String output = outputStream.toString().trim();
        assertEquals("Simba is prowling.", output);
    }

    @Test
	//testMakeSound()
    public void testMakeSound() {
        lion1.makeSound();
        String output = outputStream.toString().trim();
        assertEquals("Simba is roaring.", output);
    }


    @Test
	//testGetName()
    public void testGetName() {
        assertEquals("Simba", lion1.getName());
    }


    @Test
	//testGetAge()
    public void testGetAge() {
        assertEquals(5, lion1.getAge());
    }

    @Test
	//testEquals()
    public void testEquals() {
        Lion lion3 = new Lion("Simba", 5, "Lion", "Golden");
        assertTrue(lion1.equals(lion3), "Lions with same properties should be equal.");
        assertFalse(lion1.equals(lion2), "Lions with different properties should not be equal.");
    }

    @Test
	//testToString()
    public void testToString() {
        String expected = "Lion [Name: Simba, Age: 5, Species: Lion, Color: Golden]";
        assertEquals(expected, lion1.toString());
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }
}

