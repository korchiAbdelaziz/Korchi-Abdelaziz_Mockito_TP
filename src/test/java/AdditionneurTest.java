import MQL.Mockito.Additionneur;
import MQL.Mockito.IAddition;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AdditionneurTest {

    @Test
    public void testAdditionReelle() {

        IAddition addition = new Additionneur();

        int result = addition.add(10, 20);

        assertEquals(30, result);
    }
}
