package alvitogamestore.sc;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.LinkedHashMap;
import java.util.SequencedMap;
import java.util.TreeMap;

public class SequencedMapTest {
    @Test
    void example() {
        SequencedMap<String, Object> person = new TreeMap<>();
        person.put("name", "Muhammad Alvito Madisyahputra");
        person.put("id", 1);
        person.put("age", 22);
        person.put("isMarried", false);
        // person.putFirst("email", "alvito@example.com"); // Unsupported Operation

        Assertions.assertEquals(22, person.firstEntry().getValue());
        Assertions.assertEquals("Muhammad Alvito Madisyahputra", person.lastEntry().getValue());

        SequencedMap<String, Object> reversedPerson = person.reversed();
        Assertions.assertEquals(22, reversedPerson.lastEntry().getValue());
        Assertions.assertEquals("Muhammad Alvito Madisyahputra", reversedPerson.firstEntry().getValue());
    }

    @Test
    void example2() {
        SequencedMap<String, Object> person = new LinkedHashMap<>();
        person.putFirst("name", "Muhammad Alvito Madisyahputra"); // name
        person.putFirst("id", 1); // id, name
        person.putLast("age", 22); // id, name, age
        person.putLast("isMarried", false); // id, name, age, isMarried
        person.putFirst("email", "alvito@example.com"); // email, id, name, age, isMarried

        Assertions.assertEquals("alvito@example.com", person.firstEntry().getValue());
        Assertions.assertEquals(false, person.lastEntry().getValue());
    }
}
