package com.example.lab08;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class CustomListTest {
    @Test
    public void testHasCity() {
        CustomList list = new CustomList();
        City calgary = new City("Calgary", "AB");
        list.addCity(calgary);
        // This will fail initially because hasCity() doesn't exist
        assertTrue(list.hasCity(calgary));
    }
    private CustomList list;
    private City calgary;
    private City edmonton;

    @BeforeEach
    public void setUp() {
        list = new CustomList();
        calgary = new City("Calgary", "AB");
        edmonton = new City("Edmonton", "AB");
    }

    // ---- 1) hasCity test (RED) ----
    @Test
    public void testHasCity_afterAddingCity_returnsTrue() {
        list.addCity(calgary);
        // initially this will fail because hasCity doesn't exist or returns wrong value
        assertTrue(list.hasCity(calgary), "hasCity should return true after adding the city");
    }

    // ---- 2) delete city test (add later) ----
    @Test
    public void testDeleteCity_removesCity_andReturnsTrue() {
        list.addCity(calgary);
        assertTrue(list.hasCity(calgary));
        assertTrue(list.delete(calgary), "delete should return true when city existed and was removed");
        assertFalse(list.hasCity(calgary), "city should no longer be present after deletion");
    }

    @Test
    public void testDeleteCity_returnFalse_whenCityNotPresent() {
        // deleting city that wasn't added should return false and not throw
        assertFalse(list.delete(edmonton), "delete should return false when city not present");
    }

    // ---- 3) count cities test (add later) ----
    @Test
    public void testCountCities_reflectsNumberOfCities() {
        assertEquals(0, list.countCities(), "count should be 0 initially");
        list.addCity(calgary);
        assertEquals(1, list.countCities(), "count should be 1 after adding one city");
        list.addCity(edmonton);
        assertEquals(2, list.countCities(), "count should be 2 after adding second city");
        list.delete(calgary);
        assertEquals(1, list.countCities(), "count should reflect deletions");
    }

    // Extra: duplicates behavior (optional, but good to test)
    @Test
    public void testAddDuplicateCity_countDoesNotIncrease_ifDuplicatesNotAllowed() {
        list.addCity(calgary);
        list.addCity(new City("Calgary", "AB")); // same data
        // If your design prevents duplicates, count should remain 1:
        assertEquals(1, list.countCities(), "duplicate city should not increase count if duplicates are disallowed");
    }
}
