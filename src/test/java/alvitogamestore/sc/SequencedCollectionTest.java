package alvitogamestore.sc;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;
import java.util.SequencedCollection;

public class SequencedCollectionTest {
    @Test
    void example() {
        SequencedCollection<String> names = new ArrayList<>();
        names.addLast("Madisyahputra");
        names.addFirst("Alvito");
        names.addFirst("Muhammad");

        Assertions.assertEquals("Muhammad", names.getFirst());
        Assertions.assertEquals("Madisyahputra", names.getLast());

        SequencedCollection<String> reversedNames = names.reversed();
        Assertions.assertEquals(List.of("Madisyahputra", "Alvito", "Muhammad"), reversedNames);

        String removedFirstName = names.removeFirst();
        Assertions.assertEquals("Muhammad", removedFirstName);
        Assertions.assertEquals("Alvito", names.getFirst());

        String removedLastName = names.removeLast();
        Assertions.assertEquals("Madisyahputra", removedLastName);
        Assertions.assertEquals("Alvito", names.getLast());
    }
}
