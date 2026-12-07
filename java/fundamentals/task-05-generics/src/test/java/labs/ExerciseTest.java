package labs;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
@Tag("exercise")
class ExerciseTest {
@Test void strings(){Repository<String,Integer> r=new MemoryRepository<>(); r.put("one",1); assertEquals(Optional.of(1),r.get("one")); r.put("one",2); assertEquals(Optional.of(2),r.get("one")); assertEquals(1,r.size());}
@Test void differentTypes(){Repository<Integer,String> r=new MemoryRepository<>(); r.put(3,"three"); assertEquals(Optional.of("three"),r.get(3)); assertTrue(r.remove(3)); assertFalse(r.remove(3)); assertTrue(r.get(3).isEmpty()); assertEquals(0,r.size());}
@Test void isolation(){Repository<String,String> a=new MemoryRepository<>(), b=new MemoryRepository<>(); a.put("a","x"); assertTrue(b.get("a").isEmpty()); }
}
