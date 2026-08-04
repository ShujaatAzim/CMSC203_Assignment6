/*
 * Class: CMSC203
 * Instructor: Dr. Grinberg
 * Description: This class tests the Circus class.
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

public class CircusTestStudent {

    private Circus circus;

    @BeforeEach
    public void setUp() {
        circus = new Circus();
    }

    @Test
    public void testConstructor() {
        assertNotNull(circus);
    }

    @Test
    public void testAddAnimal() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow", "images/bird.png");
        circus.addAnimal(bird);

        assertEquals(1, circus.getAnimals().size());
        assertEquals(bird, circus.getAnimals().get(0));
    }

    @Test
    public void testAddPerson() {
        Clerk clerk = new Clerk("John", 30, 5, "Ticket Clerk", "images/clerk.png");
        circus.addPerson(clerk);

        assertEquals(1, circus.getPersons().size());
        assertEquals(clerk, circus.getPersons().get(0));
    }

    @Test
    public void testAddBuilding() {
        Arena arena = new Arena("Red", 100.0, 50.0, "images/arena.png");
        circus.addBuilding(arena);

        assertEquals(1, circus.getBuildings().size());
        assertEquals(arena, circus.getBuildings().get(0));
    }

    @Test
    public void testSearchAnimalByName() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow", "images/bird.png");
        circus.addAnimal(bird);

        assertEquals(bird, circus.searchAnimalByName("Tweety"));
    }

    @Test
    public void testSearchAnimalByNameNotFound() {
        assertNull(circus.searchAnimalByName("Unknown"));
    }

    @Test
    public void testSortAnimalsByAge() {
        circus.addAnimal(new Bird("Older", 5, "Bird", "Blue", "img1"));
        circus.addAnimal(new Lion("Younger", 2, "Lion", "Gold", "img2"));

        circus.sortAnimalsByAge();

        assertEquals("Younger", circus.getAnimals().get(0).getName());
        assertEquals("Older", circus.getAnimals().get(1).getName());
    }

    @Test
    public void testSortAnimalsByName() {
        circus.addAnimal(new Lion("Zebra", 4, "Lion", "Gold", "img1"));
        circus.addAnimal(new Bird("Alpha", 2, "Bird", "Blue", "img2"));

        circus.sortAnimalsByName();

        assertEquals("Alpha", circus.getAnimals().get(0).getName());
        assertEquals("Zebra", circus.getAnimals().get(1).getName());
    }

    @Test
    public void testGetAnimals() {
        assertNotNull(circus.getAnimals());
        assertEquals(0, circus.getAnimals().size());
    }

    @Test
    public void testGetPersons() {
        assertNotNull(circus.getPersons());
        assertEquals(0, circus.getPersons().size());
    }

    @Test
    public void testGetBuildings() {
        assertNotNull(circus.getBuildings());
        assertEquals(0, circus.getBuildings().size());
    }
}