package cat.itacademy.s04.t02.n01.fruit.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;

class FruitTest {
    @Test
    void of_givenNameAndWeight_returnsFruitWithThoseValues() {
        Fruit fruit = Fruit.of("Apple", 10);

        assertEquals("Apple", fruit.getName());
        assertEquals(10, fruit.getWeightInKilos());
    }

    @Test
    void of_whenNotYetPersisted_hasNullId() {
        Fruit fruit = Fruit.of("Apple", 10);

        assertNull(fruit.getId());
    }

    @Test
    void update_givenNewNameAndWeight_replacesBothValues() {
        Fruit fruit = Fruit.of("Apple", 10);
        fruit.update("Kiwi", 5);

        assertEquals("Kiwi", fruit.getName());
        assertEquals(5, fruit.getWeightInKilos());
    }
}
