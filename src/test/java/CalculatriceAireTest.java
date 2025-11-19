import MQL.Mockito.CalculatriceAire;
import MQL.Mockito.Cercle;
import MQL.Mockito.Rectangle;
import org.junit.jupiter.api.Test;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatriceAireTest {

    @Test
    public void testSommeAires() {
        Rectangle r = new Rectangle(2, 3); // aire = 6
        Cercle c = new Cercle(1); // aire = 3.1415...

        CalculatriceAire calc = new CalculatriceAire();
        double resultat = calc.aire(Arrays.asList(r, c));

        assertEquals(6 + Math.PI, resultat, 0.0001);
    }
}
