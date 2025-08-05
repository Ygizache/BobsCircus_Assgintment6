import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

public class DogJUnitTest {

    private Dog dog;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private 	final PrintStream originalOut = System.out;

    @BeforeEach
	//setUp()
    void setUp() {
        dog = new Dog("Buddy", 5, "Bulldog", "Brown");
        System.setOut(new PrintStream(outputStream));
    }

	@Test
	//testMove()
	void testMove() {
        dog.move();
        String output = outputStream.toString().trim();
        assertEquals("Buddy is running.", output);
    }

    @Test
	//testMakeSound()
    void testMakeSound() {
        dog.makeSound();
        String output = outputStream.toString().trim();
        assertEquals("Buddy is barking.", output);
    }

    @Test
	//testGetName()
    void testGetName() {
        assertEquals("Buddy", dog.getName());
    }


    @Test
	//testGetAge()
    void testGetAge() {
        assertEquals(5, dog.getAge());
    }


    @Test
	//testEquals()
    void testEquals() {
        Dog sameDog = new Dog("Buddy", 5, "Bulldog", "Brown");
        Dog differentDog = new Dog("Max", 3, "Poodle", "White");
        assertTrue(dog.equals(sameDog), "Dogs with same properties should be equal.");
        assertFalse(dog.equals(differentDog), "Dogs with different properties should not be equal.");
    }

    @Test
	//testToString()
    void testToString() {
        String expected = "Dog [Name: Buddy, Age: 5, Species: Bulldog, Color: Brown]";
        assertEquals(expected, dog.toString());
    }

    @Test
	//testClone()
    void testClone() {
        Dog clonedDog = dog.clone();
        assertEquals(dog, clonedDog);
        assertNotSame(dog, clonedDog, "Clone should create a new object, not reference the same one.");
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
