/*
 * Class: CMSC203
 * Instructor: Dr. Grinberg
 * Description: This class tests the Arena class.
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

public class ArenaTestStudent {

    private Arena arena;

    @BeforeEach
    public void setUp() {
        arena = new Arena("Red", 100.0, 50.0, "images/arena.png");
    }

    @Test
    public void testConstructor() {
        assertNotNull(arena);
    }

    @Test
    public void testGetColor() {
        assertEquals("Red", arena.getColor());
    }

    @Test
    public void testGetLength() {
        assertEquals(100.0, arena.getLength());
    }

    @Test
    public void testGetWidth() {
        assertEquals(50.0, arena.getWidth());
    }

    @Test
    public void testGetBuildingType() {
        assertEquals("Arena", arena.getBuildingType());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/arena.png", arena.getImagePath());
    }

    @Test
    public void testSetColor() {
        arena.setColor("Blue");
        assertEquals("Blue", arena.getColor());
    }

    @Test
    public void testSetSize() {
        arena.setSize(200.0, 150.0);
        assertEquals(200.0, arena.getLength());
        assertEquals(150.0, arena.getWidth());
    }

    @Test
    public void testSetBuildingType() {
        arena.setBuildingType("Big Arena");
        assertEquals("Big Arena", arena.getBuildingType());
    }

    @Test
    public void testToString() {
        String expected = "\nBuilding Type: Arena \nColor: Red \nSize: 100.0 x 50.0\n";
        assertEquals(expected, arena.toString());
    }
}