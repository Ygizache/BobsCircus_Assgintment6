import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class HorseJUnitTest {

    private Horse horse;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private 	final PrintStream originalOut = System.out;

    @BeforeEach
	//setUp()
    void setUp() {
        horse = new Horse("Thunder", 7, "Arabian", "Black");
        System.setOut(new PrintStream(outputStream));
    }

	@Test
	//testMove()
	void testMove() {
        horse.move();
        String output = outputStream.toString().trim();
        assertEquals("Thunder is galloping.", output);
    }

    @Test
	//testMakeSound()
    void testMakeSound() {
        horse.makeSound();
        String output = outputStream.toString().trim();
        assertEquals("Thunder is neighing.", output);
    }


    @Test
	//testGetName()
    void testGetName() {
        assertEquals("Thunder", horse.getName());
    }


    @Test
	//testGetAge()
    void testGetAge() {
        assertEquals(7, horse.getAge());
    }


    @Test
	//testEquals()
    void testEquals() {
        Horse sameHorse = new Horse("Thunder", 7, "Arabian", "Black");
        Horse differentHorse = new Horse("Storm", 5, "Mustang", "Brown");
        assertTrue(horse.equals(sameHorse), "Horses with same properties should be equal.");
        assertFalse(horse.equals(differentHorse), "Horses with different properties should not be equal.");
    }

    @Test
	//testToString()
    void testToString() {
        String expected = "Horse [Name: Thunder, Age: 7, Species: Arabian, Color: Black]";
        assertEquals(expected, horse.toString());
    }

    @org.junit.jupiter.api.AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }
}

