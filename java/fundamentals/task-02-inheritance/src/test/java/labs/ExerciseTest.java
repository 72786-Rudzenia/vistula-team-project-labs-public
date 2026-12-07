package labs;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.util.*;
@Tag("exercise")
class ExerciseTest {
@Test void rectangle(){ Shape s=new Rectangle(3,4); assertEquals("rectangle",s.getName()); assertEquals(12,s.area(),1e-9); assertEquals(10,new Rectangle(2,5).area(),1e-9); }
@Test void circle(){ Shape s=new Circle(2); assertEquals("circle",s.getName()); assertEquals(4*Math.PI,s.area(),1e-9); }
@Test void polymorphism(){ List<Shape> shapes=List.of(new Rectangle(2,3),new Circle(1)); assertEquals(6+Math.PI,shapes.stream().mapToDouble(Shape::area).sum(),1e-9); }
}
