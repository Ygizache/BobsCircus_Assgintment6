import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
	//setUp()
    void setUp() {
        office = new TicketingOffice("Blue", 40.0, 20.0);
    }

    @Test
	//testConstructor()
    void testConstructor() {
        assertEquals("Blue", office.getColor());
        assertEquals(40.0, office.getLength(), 0.001);
        assertEquals(20.0, office.getWidth(), 0.001);
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
	//testSetSize()
    void testSetSize() {
        office.setSize(50.0, 25.0);
        assertEquals(50.0, office.getLength(), 0.001);
        assertEquals(25.0, office.getWidth(), 0.001);
    }


	@Test
	//testSetColor()
	void testSetColor() {
        office.setColor("Red");
        assertEquals("Red", office.getColor());
    }


    @Test
	//testSetBuildingType()
    void testSetBuildingType() {
        office.setBuildingType("VIP Ticket Office");
        assertEquals("VIP Ticket Office", office.getBuildingType());
    }

      
    @Test
	//testToString()	
    void testToString() {
        String output = office.toString();
        assertTrue(output.contains("Ticketing Office"));
        assertTrue(output.contains("Blue"));
        assertTrue(output.contains("40.0"));
        assertTrue(output.contains("20.0"));
    }





    
    
}
