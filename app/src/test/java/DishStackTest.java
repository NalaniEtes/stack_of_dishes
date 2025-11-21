package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class DishStackTest {
    @Test
    public void tesstInitialSize() {
        DishStack stack = new DishStack();
        assertEquals(0, stack.size());
    }

    @Test 
    public void testPushIncreasesSize() {
        DishStack stack = new DishStack();
        stack.push(new Dish("Dish 1"));
        stack.push(new Dish("Dish 2"));
        assertEquals(2, stack.size());
    }

    @Test
    public void testPeekDoesNotRemove() {
        DishStack stack = new DishStack();
        Dish dish = new Dish("Test Dish");
        stack.push(dish);

        Dish peeked = stack.peek();

        assertEquals("Test Dish", peeked.getDescription());
        assertEquals(1, stack.size());
    }

    @Test
    public void testPopRemovesDish() {
        DishStack stack = new DishStack();
        Dish dish = new Dish("Pop Dish");
        stack.push(dish);

        Dish popped = stack.pop();

        assertEquals("Pop Dish", popped.getDescription());
        assertEquals(0, stack.size());
    }

    @Test 
    public void testOrderIsLIFO() {
        DishStack stack = new DishStack();
        stack.push(new Dish("First"));
        stack.push(new Dish("Second"));

        Dish popped = stack.pop();
        assertEquals("Second", popped.getDescription());
    }

    @Test
    public void testPopOnEmptyReturnsNull() {
        DishStack stack = new DishStack();
        Dish popped = stack.pop();
        assertNull(popped);
    }

    @Test
    public void testPushWhenFull() {
        DishStack stack = new DishStack(2);
        stack.push(new Dish("One"));
        stack.push(new Dish("Two"));

        stack.push(new Dish("Three"));

        assertEquals(2, stack.size());
    }
}