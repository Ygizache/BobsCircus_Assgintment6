import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
	//testSetSize()
    void testSetSize() {
    	arena.setSize(120.0, 60.0);
    	assertEquals(120.0, arena.getLength(), 0.001, "Length not set correctly.");
    	assertEquals(60.0, arena.getWidth(), 0.001, "Width not set correctly.");
    }
    @Test
	//testSetColor()
     void testSetColor() {
    	arena.setColor("Red");
    	assertEquals("Red", arena.getColor(), "Color not updated correctly.");
    }

    @Test
	//testSetBuildingType()
      void testSetBuildingType() {
    	arena.setBuildingType("Outdoor Arena");
    	assertEquals("Outdoor Arena", arena.getBuildingType(), "Building type not updated correctly.");
    }
      
    @Test
	//testToString()
     void testToString () {
    	String output = arena.toString();
    	assertTrue(output.contains("Arena"), "toString() missing building type.");
    	assertTrue(output.contains("Blue"), "toString() missing color.");
    	assertTrue(output.contains("100.0"), "toString() missing length.");
    	assertTrue(output.contains("50.0"), "toString() missing width.");
    }
    
    
}
