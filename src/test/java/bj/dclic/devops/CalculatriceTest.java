package bj.dclic.devops;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class CalculatriceTest {
    @Test
    void additionDeuxEtTroisDonneCinq() {
        assertEquals(5, new Calculatrice().additionner(2, 3));
    }
}
