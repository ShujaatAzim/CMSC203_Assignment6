/*
 * Class: CMSC203
 * Instructor: Dr. Grinberg
 * Description: This class tests the Lion class.
 * Due: 08/03/2026
 * Platform/compiler: Eclipse
 * I pledge that I have completed the programming
 * assignment independently. I have not copied the code
 * from a student or any source. I have not given my code
 * to any student.
 * Print your Name here: Shujaat Azim
 */

import static org.junit.jupiter.api.Assertions.*;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LionTestStudent {

    private Lion lion;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        lion = new Lion("Simba", 5, "Lion", "Golden", "images/lion.png");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    public void testConstructor() {
        assertNotNull(lion);
    }

    @Test
    public void testGetName() {
        assertEquals("Simba", lion.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(5, lion.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Lion", lion.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Golden", lion.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/lion.png", lion.getImagePath());
    }

    @Test
    public void testToString() {
        String expected =
            "Lion [Name: Simba, Age: 5, Species: Lion, Color: Golden]";
        assertEquals(expected, lion.toString());
    }

    @Test
    public void testMakeSound() {
        lion.makeSound();
        assertEquals("Roar!" + System.lineSeparator(),
                     outputStream.toString());
    }

    @Test
    public void testMove() {
        lion.move();

        String output = outputStream.toString().replace("\r\n", "\n");

        assertEquals("Prowls.\n\n", output);
    }
}