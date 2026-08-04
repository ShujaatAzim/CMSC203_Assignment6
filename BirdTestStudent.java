/*
 * Class: CMSC203
 * Instructor: Dr. Grinberg
 * Description: This class tests the Bird class.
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

public class BirdTestStudent {

    private Bird bird;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUp() {
        bird = new Bird("Tweety", 2, "Canary", "Yellow", "images/bird.png");
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    public void tearDown() {
        System.setOut(originalOut);
        outputStream.reset();
    }

    @Test
    public void testConstructor() {
        assertNotNull(bird);
    }

    @Test
    public void testGetName() {
        assertEquals("Tweety", bird.getName());
    }

    @Test
    public void testGetAge() {
        assertEquals(2, bird.getAge());
    }

    @Test
    public void testGetSpecies() {
        assertEquals("Canary", bird.getSpecies());
    }

    @Test
    public void testGetColor() {
        assertEquals("Yellow", bird.getColor());
    }

    @Test
    public void testGetImagePath() {
        assertEquals("images/bird.png", bird.getImagePath());
    }

    @Test
    public void testToString() {
        String expected =
            "Bird [Name: Tweety, Age: 2, Species: Canary, Color: Yellow]";
        assertEquals(expected, bird.toString());
    }

    @Test
    public void testMakeSound() {
        bird.makeSound();
        assertEquals("Chirp!" + System.lineSeparator(),
                     outputStream.toString());
    }

    @Test
    public void testMove() {
        bird.move();

        String output = outputStream.toString().replace("\r\n", "\n");

        assertEquals("Flies.\n\n", output);
    }
}