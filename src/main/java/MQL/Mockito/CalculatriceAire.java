package MQL.Mockito;

import java.util.List;

public class CalculatriceAire {

    public double aire(List<IForme> formes) {
        double somme = 0;

        for (IForme f : formes) {
            somme += f.aire();
        }

        return somme;
    }
}
