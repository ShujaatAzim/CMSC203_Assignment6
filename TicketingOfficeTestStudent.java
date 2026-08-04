/*
 * Class: CMSC203
 * Instructor: Dr. Grinberg
 * Description: This class tests the TicketingOffice class.
 * Due: 08/03/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Shujaat Azim
 */

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeTestStudent {

    private TicketingOffice office;

    @BeforeEach
    public void setUp() {
        office = new TicketingOffice("Blue", 40.0, 20.0, "images/ticketingoffice.png");
    }

    @Test
    public void testConstructor() {
        assertNotNull(office);
    }

    @Test
    public void testGetColor() {
        assertEquals("Blue", office.getColor());
    }

    @Test
    public void testGetLength() {
        assertEquals(40.0, office.getLength());
    }

    @Test
    public void testGetWidth() {
        assertEquals(20.0, office.getWidth());
    }

    @Test
    public void testGetBuildingType() {
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/ticketingoffice.png", office.getImagePath());
    }

    @Test
    public void testSetColor() {
        office.setColor("Green");
        assertEquals("Green", office.getColor());
    }

    @Test
    public void testSetSize() {
        office.setSize(60.0, 30.0);
        assertEquals(60.0, office.getLength());
        assertEquals(30.0, office.getWidth());
    }

    @Test
    public void testSetBuildingType() {
        office.setBuildingType("Office");
        assertEquals("Office", office.getBuildingType());
    }

    @Test
    public void testToString() {
        String expected = "TicketingOffice [Color: Blue, Length: 40.00, Width: 20.00]";
        assertEquals(expected, office.toString());
    }
}