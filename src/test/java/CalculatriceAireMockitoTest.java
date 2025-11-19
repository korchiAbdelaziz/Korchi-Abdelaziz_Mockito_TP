import MQL.Mockito.CalculatriceAire;
import MQL.Mockito.IForme;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.*;
import java.util.Arrays;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatriceAireMockitoTest {

    @Test
    public void testAireCarreAvecMock() {
        // 1. Créer un mock
        IForme carreMock = mock(IForme.class);

        // 2. Simuler que aire() retourne 4
        when(carreMock.aire()).thenReturn(4.0);

        CalculatriceAire calc = new CalculatriceAire();

        // 3. Appeler la méthode à tester
        double resultat = calc.aire(Arrays.asList(carreMock));

        // 4. Vérifier la valeur
        assertEquals(4.0, resultat);

        // 5. Vérifier que aire() a bien été appelé
        verify(carreMock).aire();
    }
}
