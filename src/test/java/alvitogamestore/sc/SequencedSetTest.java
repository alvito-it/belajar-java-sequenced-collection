package alvitogamestore.sc;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.SequencedSet;
import java.util.Set;
import java.util.TreeSet;

public class SequencedSetTest {
    @Test
    void example() {
        SequencedSet<String> names = new TreeSet<>();
        names.add("Doni");
        names.add("Risa");
        names.add("Alvito");
        // names.addFirst("Toni"); // Unsupported Operation

        Assertions.assertEquals("Alvito", names.getFirst());
        Assertions.assertEquals("Risa", names.getLast());

        SequencedSet<String> reversedNames = names.reversed();
        Assertions.assertEquals(Set.of("Risa", "Doni", "Alvito"), reversedNames);

        String removedFirstName = reversedNames.removeFirst();
        Assertions.assertEquals("Risa", removedFirstName);
        Assertions.assertEquals("Doni", reversedNames.getFirst());

        String removedLastName = reversedNames.removeLast();
        Assertions.assertEquals("Alvito", removedLastName);
        Assertions.assertEquals("Doni", reversedNames.getLast());
    }
}
