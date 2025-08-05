import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class BirdJUnitTest {

    private Bird bird;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUp() {
        bird = new Bird("Tweety", 2, "Canary", "Yellow");
        System.setOut(new PrintStream(outputStream));
    }

    @Test
	//testMove()
    void testMove() {
   bird.move();
   String output = outputStream.toString().trim();
   assertEquals("Tweety is flying.", output);
    }
    @Test
	//testMakeSound()
     void testMakeSound() {
    	bird.makeSound();
    	String output = outputStream.toString().trim();
    	assertEquals("Tweety is chirping.", output);
    }
    @Test
	//testGetName()
     void testGetName() {
    	assertEquals("Tweety", bird.getName());
    }
    @Test
	//testGetAge()
    void testGetAge() {
    	assertEquals(2,bird.getAge());
    }

    @Test
	//testEquals()
    void testEquals () {
    	Bird sameBird = new Bird("Tweety", 2, "Canary", "Yellow");
    	Bird differentBird = new Bird ("Bluey", 3, "Parrot", "Blue");
    	assertTrue(bird.equals(sameBird), "Birds with same properties should be equal.");
    	assertFalse(bird.equals(differentBird), "Birds with different properties should not be equal.");
    }

    @Test
	//testToString()
      void testToString() {
    	String expected = "Bird [Name: Tweety, Age: 2, Species: Canary, Color: Yellow]";
    	assertEquals(expected, bird.toString());
    }
    @BeforeEach
    void resetOutputStream() {
        outputStream.reset();
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }
}
