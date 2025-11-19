import MQL.Mockito.IAddition;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

public class AdditionTestMockito {

    @Test
    public void testAdditionAvecMock() {

        // Création mock
        IAddition additionMock = mock(IAddition.class);

        // Simulation du comportement
        when(additionMock.add(10, 20)).thenReturn(30);

        // Test
        int result = additionMock.add(10, 20);

        assertEquals(30, result);

        // Vérification que add() a été appelé
        verify(additionMock).add(10, 20);
    }
}
