import MQL.Mockito.CalculatriceAire;
import MQL.Mockito.IForme;

import org.junit.jupiter.api.Test;


import org.mockito.Mock;
import org.mockito.InjectMocks;


import static org.mockito.Mockito.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.Arrays;


public class CalculatriceAireMockitoTest {

    @Mock
    private IForme carreMock;   // Mock de IForme

    @InjectMocks
    private CalculatriceAire calc;  // Mockito crée et injecte automatiquement

    @Test
    public void testAireCarreAvecMock() {

        // Simuler aire() = 4 pour le carré
        when(carreMock.aire()).thenReturn(4.0);

        // Appeler la méthode
        double resultat = calc.aire(Arrays.asList(carreMock));

        // Vérifier le résultat
        assertEquals(4.0, resultat);

        // Vérifier l'appel de aire()
        verify(carreMock).aire();
    }
}
