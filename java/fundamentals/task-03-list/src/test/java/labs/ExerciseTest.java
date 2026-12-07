package labs;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
@Tag("exercise")
class ExerciseTest {
@Test void insertionOrderAndDuplicates(){ var t=new TaskList(); t.add("Git"); t.add("Java"); t.add("Git"); assertEquals(List.of("Git","Java","Git"),t.all()); }
@Test void removeOne(){ var t=new TaskList(); t.add("a"); t.add("a"); assertTrue(t.remove("a")); assertEquals(List.of("a"),t.all()); assertFalse(t.remove("missing")); }
@Test void filter(){ var t=new TaskList(); t.add("Java"); t.add("Git"); t.add("Java tests"); assertEquals(List.of("Java","Java tests"),t.containing("Java")); }
@Test void snapshot(){var t=new TaskList(); t.add("a"); var before=t.all(); t.add("b"); assertEquals(List.of("a"),before); }
}
