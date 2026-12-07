package labs;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
class SmokeTest { @Test void jdkIsAvailable() { assertTrue(Runtime.version().feature() >= 17); } }
