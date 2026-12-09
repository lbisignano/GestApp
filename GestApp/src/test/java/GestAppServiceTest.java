import it.sabanet.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.List;

import static it.sabanet.StatoProgetto.*;
import static org.junit.jupiter.api.Assertions.*;

public class GestAppServiceTest {

    private GestAppService service;
    private Dipendente dip, dip1, dip2, dip3;
    private Progetto pro, pro1, pro2, pro3, pro4;

    @BeforeEach
    void setDipendentiProgetti(){
        service = new GestAppService();
        dip = new Dipendente("Leonardo", "Bisignano", "l.bisignano@sabanet.it", "tirocinante", "sviluppo");
        dip1 = new Dipendente("Antonio", "Bisignano", "l.bisignano@sabanet.it", "tirocinante", "testing");
        dip2 = new Dipendente("Paolo", "Rossi", "p.rossi@gmail.com", "consulente", "consulenza");
        dip3 = new Dipendente("Pippo", "Pluto", "pippo@sabanet.it", "Team leader sviluppo", "sviluppo");

        pro = Progetto.builder("GestApp", LocalDate.of(2026, 11, 30), IN_CORSO).build();
        pro1 = Progetto.builder("Saba", LocalDate.of(2026, 6, 22), ANNULLATO).data_fine(LocalDate.of(2026, 9, 2)).build();
        pro2 = Progetto.builder("Net", LocalDate.of(2026, 10, 14), IN_ATTESA).build();
        pro3 = Progetto.builder("Recon", LocalDate.of(2026, 2, 17), IN_CORSO).descrizione("Ricognizione OSINT Eni").build();
        pro4 = Progetto.builder("MyChat", LocalDate.of(2026, 11, 30), IN_CORSO).build();
    }

    @Test
    @DisplayName("Aggiunta dipendente - favorevole")
    void aggiungiDipendenteTest(){
        service.aggiungiDipendente(dip);
        assertTrue(service.getDipendenti().contains(dip));
    }


    @Test
    @DisplayName("Aggiunta dipendente - sfavorevole per dipendente nullo")
    void aggiungiDipendenteFallitoTest(){
        Dipendente dip = null;
        assertThrows(IllegalArgumentException.class, ()->service.aggiungiDipendente(dip));
    }

    @Test
    @DisplayName("Aggiunta progetto - favorevole")
    void aggiungiProgettoTest(){
        service.aggiungiProgetto(pro);
        assertTrue(service.getProgetti().contains(pro));
    }


    @Test
    @DisplayName("Aggiunta progetto - sfavorevole per progetto nullo")
    void aggiungiProgettoFallitoTest(){
        Progetto pro = null;
        assertThrows(IllegalArgumentException.class, ()->service.aggiungiProgetto(pro));
    }

    @Test
    @DisplayName("Assegnazione - favorevole")
    void assegnaTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiProgetto(pro);
        assertDoesNotThrow(() -> {
           service.assegna(dip,pro, 5, "tester");
        });
    }

    @Test
    @DisplayName("Assegnazione - sfavorevole perché replica")
    void assegnaReplicaTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiProgetto(pro);
        assertDoesNotThrow(() -> {
            service.assegna(dip,pro, 5, "tester");
        });

        assertThrows(AssegnazioneNonValidaException.class, ()->service.assegna(dip,pro, 1, "sviluppatore"));
    }


    @Test
    @DisplayName("Lista con dei dipendenti all'interno - favorevole")
    void getDipendentiTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip1);
        assertEquals(2, service.getDipendenti().size());
    }

    @Test
    @DisplayName("Lista di dipendenti vuota - sfavorevole")
    void getDipendentiVuotoTest(){
        assertTrue(service.getDipendenti().isEmpty());
    }

    @Test
    @DisplayName("Lista con dei progetti all'interno - favorevole")
    void getProgettiTest(){
        service.aggiungiProgetto(pro);
        service.aggiungiProgetto(pro1);
        service.aggiungiProgetto(pro2);
        assertEquals(3,service.getProgetti().size());
    }

    @Test
    @DisplayName("Lista di progetti vuota - sfavorevole")
    void getProgettiVuotoTest(){
        assertTrue(service.getProgetti().isEmpty());
    }

    @Test
    @DisplayName("Lista dei dipendenti nel caso si inserisca un reparto nullo o vuoto - Sfavorevole")
    void getDipendentiPerRepartoNulloVuoto(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip1);
        service.aggiungiDipendente(dip2);
        service.aggiungiDipendente(dip3);

        assertThrows(IllegalArgumentException.class, ()-> service.getDipendentiPerReparto(null));
        assertThrows(IllegalArgumentException.class, ()-> service.getDipendentiPerReparto(""));
    }

    @Test
    @DisplayName("Lista dei progetti in corso - favorevole")
    void getProgettiInCorsoTest(){
        service.aggiungiProgetto(pro);
        service.aggiungiProgetto(pro1);
        service.aggiungiProgetto(pro2);
        service.aggiungiProgetto(pro3);

        assertEquals(2,service.getProgettiInCorso().size());
    }

    @Test
    @DisplayName("Lista vuota  dei progetti in corso - sfavorevole")
    void getProgettiInCorsoVuotoTest(){
        assertTrue(service.getProgettiInCorso().isEmpty());
    }

    @Test
    @DisplayName("Lista con dipendenti senza progetti assegnati - favorevole")
    void getDipendentiSenzaProgettiTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip1);
        service.aggiungiDipendente(dip2);
        service.aggiungiDipendente(dip3);

        service.aggiungiProgetto(pro);

        assertDoesNotThrow(() -> {
            service.assegna(dip,pro, 19, "tester");
        });

        assertEquals(3, service.getDipendentiSenzaProgetti().size());
    }

    @Test
    @DisplayName("Tutti i dipendenti hanno almeno un progetto assegnato - sfavorevole")
    void getDipendentiSenzaProgettiVuotoTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip1);
        service.aggiungiDipendente(dip2);

        service.aggiungiProgetto(pro);

        assertDoesNotThrow(() -> {
            service.assegna(dip,pro, 19, "tester");
            service.assegna(dip1,pro, 3, "sviluppatore");
            service.assegna(dip2,pro, 8, "consulente");
        });

        assertEquals(0, service.getDipendentiSenzaProgetti().size());
    }

    @Test
    @DisplayName("Somma correttamente le ore dei progetti assegnati al dipendente - favorevole")
    void getTotaleOrePerTest(){
        service.aggiungiDipendente(dip);

        service.aggiungiProgetto(pro);
        service.aggiungiProgetto(pro4);
        service.aggiungiProgetto(pro3);

        assertDoesNotThrow(() -> {
            service.assegna(dip,pro4, 3, "tester");
            service.assegna(dip,pro, 1, "consulente");
            service.assegna(dip,pro3, 9, "sviluppatore");
        });

        assertEquals(13, service.getTotaleOrePer(dip));
    }

    @Test
    @DisplayName("La somma delle ore dei progetti assegnati al dipendente non viene fatta perché il dipendente passato non è trovato - sfavorevole")
    void getTotaleOrePerDipendenteNonTrovatoTest(){
        service.aggiungiDipendente(dip);

        service.aggiungiProgetto(pro);
        service.aggiungiProgetto(pro4);
        service.aggiungiProgetto(pro3);

        assertDoesNotThrow(() -> {
            service.assegna(dip,pro4, 3, "tester");
            service.assegna(dip,pro, 1, "consulente");
            service.assegna(dip,pro3, 9, "sviluppatore");
        });

        assertThrows(DipendenteNotFoundException.class, ()->service.getTotaleOrePer(dip3));
    }

    @Test
    @DisplayName("Progetto con più ore - favorevole")
    void getProgettoConPiuOreTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip2);
        service.aggiungiDipendente(dip3);

        service.aggiungiProgetto(pro);
        service.aggiungiProgetto(pro4);
        service.aggiungiProgetto(pro3);

        assertDoesNotThrow(() -> {
            service.assegna(dip,pro4, 3, "tester");
            service.assegna(dip,pro, 1, "consulente");
            service.assegna(dip,pro3, 9, "sviluppatore");
            service.assegna(dip2, pro, 4, "tester");
            service.assegna(dip3,pro,8, "sviluppatore");
        });

        assertEquals(pro, service.getProgettoConPiuOre());
    }

    @Test
    @DisplayName("Non restituisce nessun progetto perché non ne è stato aggiunto alcuno - sfavorevole")
    void getProgettoConPiuOreNullo(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip2);
        service.aggiungiDipendente(dip3);

        assertEquals(null, service.getProgettoConPiuOre());
    }

    @Test
    @DisplayName("Ricerca del dipendente sulla base di un id corretto")
    void getDipendenteByIdTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip2);

        assertEquals(dip2, service.getDipendenteById(dip2.getId()));
    }

    @Test
    @DisplayName("Ricerca del dipendente sulla base di un id non esistente")
    void getDipendenteByIdErratoTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip2);

        assertThrows(DipendenteNotFoundException.class, ()-> service.getDipendenteById("id-non-esistente"));
    }

    @Test
    @DisplayName("Ricerca del progetto sulla base di un id corretto")
    void getProgettoByIdTest(){
        service.aggiungiProgetto(pro4);
        service.aggiungiProgetto(pro3);

        assertEquals(pro4, service.getProgettobyId(pro4.getId()));
    }

    @Test
    @DisplayName("Ricerca del progetto sulla base di un id non esistente")
    void getProgettoByIdErratoTest(){
        service.aggiungiProgetto(pro4);
        service.aggiungiProgetto(pro3);
        assertThrows(ProgettoNotFoundException.class, ()-> service.getProgettobyId("id-non-esistente"));
    }

    @Test
    @DisplayName("Assegnazione fallita perché il progetto è ANNULLATO")
    void assegnaAnnullatoTest(){
        service.aggiungiDipendente(dip);
        service.aggiungiProgetto(pro1);

        assertThrows(AssegnazioneNonValidaException.class, ()->service.assegna(dip,pro1, 1, "sviluppatore"));
    }

    @Test
    @DisplayName("Dipendenti per reparto sviluppo")
    void getDipendentiPerReparto(){
        service.aggiungiDipendente(dip);
        service.aggiungiDipendente(dip1);
        service.aggiungiDipendente(dip2);
        service.aggiungiDipendente(dip3);

        List<Dipendente> listDip = service.getDipendentiPerReparto("sviluppo");
        assertEquals(2, listDip.size());
    }


}

