import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    //testAddBird() 
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(bird);
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Tweety", animals.get(0).getName());
    }

    @Test
    //testDisplayAnimals() 
    void testDisplayAnimals() {
        circus.addAnimal(new Dog("Max", 5, "Bulldog", "Gray"));
        circus.addAnimal(new Bird("Sky", 1, "Parrot", "Green"));
        assertEquals(2, circus.getAnimals().size());
    }

    @Test
    //testSortAnimalsByAge() 
    void testSortAnimalsByAge() {
        Dog dog = new Dog("Max", 5, "Bulldog", "Gray");
        Bird bird = new Bird("Sky", 1, "Parrot", "Green");
        circus.addAnimal(dog);
        circus.addAnimal(bird);
        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Sky", animals.get(0).getName());
        assertEquals("Max", animals.get(1).getName());
    }

    @Test
    //testSortAnimalsByName()
    void testSortAnimalsByName() {
        Dog dog = new Dog("Zebra", 3, "Bulldog", "Gray");
        Bird bird = new Bird("Alpha", 2, "Canary", "Yellow");
        circus.addAnimal(dog);
        circus.addAnimal(bird);
        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Alpha", animals.get(0).getName());
        assertEquals("Zebra", animals.get(1).getName());
    }


    @Test
    //testSearchAnimalByName() 
    void testSearchAnimalByName() {
        Dog dog = new Dog("Buddy", 4, "Beagle", "Brown");
        circus.addAnimal(dog);
        Animal found = circus.searchAnimalByName("Buddy");
        assertNotNull(found);
        assertEquals("Buddy", found.getName());
    }

     @Test
    //testAddAndDisplayTickets() 
     void testAddAndDisplayTickets() {
         Ticket ticket = new Ticket("MONDAY", 20.0, 25);
         circus.addTicket(ticket);
         List<Ticket> tickets = circus.getTickets();
         assertEquals(1, tickets.size());
         assertEquals("MONDAY", tickets.get(0).getDayOfWeek());
     }
 }




