package labs;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
@Tag("exercise")
class ExerciseTest {
@Test void constructorAndGetters() { StudentInfo s=new StudentCard("example-login",22); assertEquals("example-login",s.getStudentId()); assertEquals(22,s.getGroup()); }
@Test void anotherStudent() { StudentInfo s=new StudentCard("another-login",6); assertEquals("another-login",s.getStudentId()); assertEquals(6,s.getGroup()); }
@Test void myIdentity() { var s=StudentCard.me(); var id=s.getStudentId(); assertNotNull(id); assertTrue(id.matches("[A-Za-z0-9][A-Za-z0-9-]{0,38}")); assertNotEquals("TODO",id); assertTrue(s.getGroup()>0); var expected=System.getProperty("studentId"); if(expected!=null) assertEquals(expected,id); }
}
