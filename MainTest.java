import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Assumptions;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

@Test

            void testdlazera() {
        Assertions.assertEquals(1, Main.silnia(0));
        }
        @Test
        void testdlajeden() {
            Assertions.assertEquals(1, Main.silnia(1));
        }
        @Test
            void testdlapiec() {
                Assertions.assertEquals(120, Main.silnia(5));
            }
            @Test
                void testdladwadziescia() {
                    Assertions.assertEquals(479001600, Main.silnia(12));
                }
}