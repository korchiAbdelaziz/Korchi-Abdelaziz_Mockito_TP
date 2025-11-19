import MQL.Mockito.IAddition;
import org.junit.jupiter.api.Test;


import org.mockito.Mock;


import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;


public class AdditionTestMockito {


    @Mock
    private IAddition additionMock;

    @Test
    public void testAdditionAvecMock() {

        // Définition du comportement attendu
        when(additionMock.add(10, 20)).thenReturn(30);

        // Appel de la méthode
        int result = additionMock.add(10, 20);

        // Vérification de la valeur
        assertEquals(30, result);

        // Vérification que add() a bien été appelé
        verify(additionMock).add(10, 20);
    }
}
