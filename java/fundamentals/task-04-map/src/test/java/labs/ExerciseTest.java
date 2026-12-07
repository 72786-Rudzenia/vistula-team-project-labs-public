package labs;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
@Tag("exercise")
class ExerciseTest {
@Test void createRead(){var s=new BookStore(); var b=new Book(7,"Java"); assertTrue(s.create(b)); assertEquals(Optional.of(b),s.find(7)); assertEquals(1,s.size());}
@Test void duplicate(){var s=new BookStore(); s.create(new Book(1,"a")); assertFalse(s.create(new Book(1,"b"))); assertEquals("a",s.find(1).orElseThrow().title());}
@Test void update(){var s=new BookStore(); assertFalse(s.update(new Book(2,"a"))); s.create(new Book(2,"a")); assertTrue(s.update(new Book(2,"b"))); assertEquals(Optional.of(new Book(2,"b")),s.find(2));}
@Test void delete(){var s=new BookStore(); s.create(new Book(9,"a")); assertTrue(s.delete(9)); assertFalse(s.delete(9)); assertTrue(s.find(9).isEmpty()); assertEquals(0,s.size());}
}
