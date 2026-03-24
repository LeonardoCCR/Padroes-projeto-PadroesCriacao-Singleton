package org.example.Singleton;


import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class VersionManagerTest {

    @Test
    @DisplayName("Teste: Deve retornar versão atual")
    public void deveRetornarVersaoAtual() {
        VersionManager.getInstance().setVersion(1, 2, 3);
        assertEquals("1.2.3", VersionManager.getInstance().getActualVersion());
    }

    @Test
    @DisplayName("Teste: Incrementar Major deve resetar tudo")
    public void deveIncrementarMajorEResetarDemais() {
        VersionManager.getInstance().setVersion(1, 5, 9);
        VersionManager.getInstance().incrementMajor();

        assertEquals("2.0.0", VersionManager.getInstance().getActualVersion());
    }

    @Test
    @DisplayName("Teste: Incrementar Minor e resetar Patch")
    public void deveIncrementarMinorEResetarPatch() {
        VersionManager.getInstance().setVersion(1, 2, 5);
        VersionManager.getInstance().incrementMinor();

        assertEquals("1.3.0", VersionManager.getInstance().getActualVersion());
    }

    @Test
    @DisplayName("Teste: Deve incrementar Patch e manter demais")
    public void deveIncrementarPatchMantendoAnteriores() {
        VersionManager.getInstance().setVersion(2, 1, 0);
        VersionManager.getInstance().incrementPatch();
        assertEquals("2.1.1", VersionManager.getInstance().getActualVersion());
    }


}