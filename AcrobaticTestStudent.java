/*
 * Class: CMSC203
 * Instructor: Dr. Grinberg
 * Description: This class tests the Acrobatic class.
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

public class AcrobaticTestStudent {

    private Acrobatic acrobatic;

    @BeforeEach
    public void setUp() {
        acrobatic = new Acrobatic("Alice", 25, 4, "Acrobat", "images/acrobatic.png");
    }

    @Test
    public void testConstructor() {
        assertNotNull(acrobatic);
    }

    @Test
    public void testGetName() {
        assertEquals("Alice", acrobatic.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(25, acrobatic.getAge());
    }

    @Test
    public void testGetYearsWorked() {
        assertEquals(4, acrobatic.getYearsWorked());
    }

    @Test
    public void testGetJob() {
        assertEquals("Acrobat", acrobatic.getJob());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/acrobatic.png", acrobatic.getImagePath());
    }

    @Test
    public void testToString() {
        String expected = "Acrobatic - Name: Alice, Age: 25, Job: Acrobat, Years Worked: 4";
        assertEquals(expected, acrobatic.toString());
    }
}