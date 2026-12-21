import it.sabanet.*;
import it.sabanet.exception.AssegnazioneNonValidaException;
import it.sabanet.exception.ProgettoNotFoundException;
import it.sabanet.exception.DipendenteNotFoundException;
import it.sabanet.model.entity.Assegnazione;
import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.stream.Stream;

import static it.sabanet.model.StatoProgetto.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class GestAppServiceTest {

    @Mock
    private Dipendente dipMock, dipMock1, dipMock2, dipMock3;

    @Mock
    private Progetto proMock, proMock1, proMock2;

    @InjectMocks
    private GestAppService gest;

    @Test
    @DisplayName("Aggiunta dipendente - favorevole")
    void aggiungiDipendenteTest(){
        gest.aggiungiDipendente(dipMock);
        assertEquals(1, gest.getDipendenti().size());
    }

    @Test
    @DisplayName("Aggiunta dipendente - sfavorevole per dipendente nullo")
    void aggiungiDipendenteFallitoTest(){
        assertThrows(IllegalArgumentException.class, ()->gest.aggiungiDipendente(null));
    }

    @Test
    @DisplayName("Aggiunta progetto - favorevole")
    void aggiungiProgettoTest(){
        gest.aggiungiProgetto(proMock);
        assertTrue(gest.getProgetti().contains(proMock));
    }

    @Test
    @DisplayName("Aggiunta progetto - sfavorevole per progetto nullo")
    void aggiungiProgettoFallitoTest(){
        assertThrows(IllegalArgumentException.class, ()->gest.aggiungiProgetto(null));
    }

    @Test
    @DisplayName("Assegnazione - favorevole")
    void assegnaTest(){
        gest.aggiungiDipendente(dipMock);
        gest.aggiungiProgetto(proMock);

        assertDoesNotThrow(() -> {
           gest.assegna(dipMock,proMock, 5, "tester");
        });
        verify(dipMock, times(1)).addAssegnazioni(any());
    }

    @Test
    @DisplayName("Assegnazione - sfavorevole perché replica")
    void assegnaReplicaTest(){
        when(dipMock.getId()).thenReturn(UUID.randomUUID().toString());
        when(proMock.getId()).thenReturn(UUID.randomUUID().toString());
        setAssegnazioni(dipMock);

        gest.aggiungiProgetto(proMock);
        gest.aggiungiDipendente(dipMock);

        assertDoesNotThrow(() -> {
            gest.assegna(dipMock,proMock, 5, "tester");
        });
        assertThrows(AssegnazioneNonValidaException.class, ()->gest.assegna(dipMock,proMock, 1, "sviluppatore"));

        verify(dipMock, times(1)).addAssegnazioni(any());
    }

  @Test
    @DisplayName("Lista con dei dipendenti all'interno - favorevole")
    void getDipendentiTest(){
        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);
        assertEquals(2, gest.getDipendenti().size());
    }

    @Test
    @DisplayName("Lista di dipendenti vuota - sfavorevole")
    void getDipendentiVuotoTest(){
        assertTrue(gest.getDipendenti().isEmpty());
    }

    @Test
    @DisplayName("Lista con dei progetti all'interno - favorevole")
    void getProgettiTest(){
        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);
        gest.aggiungiProgetto(proMock2);

        assertEquals(3,gest.getProgetti().size());
    }

    @Test
    @DisplayName("Lista di progetti vuota - sfavorevole")
    void getProgettiVuotoTest(){
        assertTrue(gest.getProgetti().isEmpty());
    }

    @Test
    @DisplayName("Lista dei dipendenti nel caso si inserisca un reparto nullo o vuoto - Sfavorevole")
    void getDipendentiPerRepartoNulloVuoto(){
        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);
        gest.aggiungiDipendente(dipMock2);

        assertAll(
                ()->assertThrows(IllegalArgumentException.class, ()-> gest.getDipendentiPerReparto(null)),
                ()->assertThrows(IllegalArgumentException.class, ()-> gest.getDipendentiPerReparto(""))
        );
    }

    @Test
    @DisplayName("Lista dei progetti in corso - favorevole")
    void getProgettiInCorsoTest(){
        when(proMock.getStato()).thenReturn(IN_CORSO);
        when(proMock1.getStato()).thenReturn(COMPLETATO);
        when(proMock2.getStato()).thenReturn(IN_CORSO);
        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);
        gest.aggiungiProgetto(proMock2);

        assertEquals(2,gest.getProgettiInCorso().size());
    }

    @Test
    @DisplayName("Lista vuota  dei progetti in corso - sfavorevole")
    void getProgettiInCorsoVuotoTest(){
        when(proMock.getStato()).thenReturn(IN_ATTESA);
        when(proMock1.getStato()).thenReturn(COMPLETATO);
        when(proMock2.getStato()).thenReturn(ANNULLATO);
        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);
        gest.aggiungiProgetto(proMock2);
        assertTrue(gest.getProgettiInCorso().isEmpty());
    }

    @Test
    @DisplayName("Lista con dipendenti senza progetti assegnati - favorevole")
    void getDipendentiSenzaProgettiTest(){
        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);
        gest.aggiungiDipendente(dipMock2);

        setAssegnazioni(dipMock);

        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);
        gest.aggiungiProgetto(proMock2);


        assertDoesNotThrow(()->{
            gest.assegna(dipMock, proMock, 3, "consulenza");
            gest.assegna(dipMock, proMock1, 6, "sviluppo");
        });

        assertEquals(2, gest.getDipendentiSenzaProgetti().size());
        verify(dipMock, times(2)).addAssegnazioni(any());
    }

    @Test
    @DisplayName("Tutti i dipendenti hanno almeno un progetto assegnato - sfavorevole")
    void getDipendentiSenzaProgettiVuotoTest(){
        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);
        gest.aggiungiDipendente(dipMock2);

        setAssegnazioni(dipMock);
        setAssegnazioni(dipMock1);
        setAssegnazioni(dipMock2);

        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);
        gest.aggiungiProgetto(proMock2);

        assertDoesNotThrow(()->{
            gest.assegna(dipMock, proMock, 3, "consulenza");
            gest.assegna(dipMock1, proMock1, 6, "sviluppo");
            gest.assegna(dipMock2, proMock1, 15, "sviluppo");
            gest.assegna(dipMock, proMock2, 8, "bugfix");
        });

        assertEquals(0, gest.getDipendentiSenzaProgetti().size());
        verify(dipMock, times(2)).addAssegnazioni(any());
        verify(dipMock1, times(1)).addAssegnazioni(any());
        verify(dipMock2, times(1)).addAssegnazioni(any());
    }

    @Test
    @DisplayName("Somma correttamente le ore dei progetti assegnati al dipendente - favorevole")
    void getTotaleOrePerTest(){
        setAssegnazioni(dipMock);;

        gest.aggiungiDipendente(dipMock);
        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);
        gest.aggiungiProgetto(proMock2);

        assertDoesNotThrow(() -> {
            gest.assegna(dipMock,proMock, 3, "tester");
            gest.assegna(dipMock,proMock1, 1, "consulente");
            gest.assegna(dipMock,proMock2, 9, "sviluppatore");
        });

        assertEquals(13, gest.getTotaleOrePer(dipMock));
        verify(dipMock, times(3)).addAssegnazioni(any());
    }

    @Test
    @DisplayName("La somma delle ore dei progetti assegnati al dipendente non viene fatta perché il dipendente passato non è trovato - sfavorevole")
    void getTotaleOrePerDipendenteNonTrovatoTest(){
        setAssegnazioni(dipMock);

        gest.aggiungiDipendente(dipMock);
        gest.aggiungiProgetto(proMock);

        assertDoesNotThrow(() -> {
            gest.assegna(dipMock,proMock, 3, "tester");
        });

        assertThrows(DipendenteNotFoundException.class, ()->gest.getTotaleOrePer(dipMock1));
        verify(dipMock, times(1)).addAssegnazioni(any());
    }

    @Test
    @DisplayName("Progetto con più ore - favorevole")
    void getProgettoConPiuOreTest(){
        setAssegnazioni(dipMock);
        setAssegnazioni(dipMock1);

        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);
        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);
        gest.aggiungiProgetto(proMock2);

        assertDoesNotThrow(() -> {
            gest.assegna(dipMock,proMock, 3, "tester");
            gest.assegna(dipMock,proMock1, 1, "consulente");
            gest.assegna(dipMock1,proMock2, 9, "sviluppatore");
            gest.assegna(dipMock1,proMock1, 10, "tester");
        });

        assertEquals(proMock1, gest.getProgettoConPiuOre());
        verify(dipMock, times(2)).addAssegnazioni(any());
        verify(dipMock1, times(2)).addAssegnazioni(any());
    }

    @Test
    @DisplayName("Non restituisce nessun progetto perché non ne è stato aggiunto alcuno - sfavorevole")
    void getNessunProgettoConPiuOreTest(){
        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);

        assertEquals(null, gest.getProgettoConPiuOre());
    }

    @Test
    @DisplayName("Ricerca del dipendente sulla base di un id corretto")
    void getDipendenteByIdTest(){
        when(dipMock.getId()).thenReturn("aad7886d-d7f9-4064-81fe-c689abd584c7");
        when(dipMock1.getId()).thenReturn("475ac335-2a22-45ed-bc7c-897473983dfc");

        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);

        assertEquals(dipMock1, gest.getDipendenteById("475ac335-2a22-45ed-bc7c-897473983dfc"));
    }

    @Test
    @DisplayName("Ricerca del dipendente sulla base di un id non esistente")
    void getDipendenteByIdErratoTest(){
        when(dipMock.getId()).thenReturn("aad7886d-d7f9-4064-81fe-c689abd584c7");
        when(dipMock1.getId()).thenReturn("475ac335-2a22-45ed-bc7c-897473983dfc");

        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);

        assertThrows(DipendenteNotFoundException.class, ()-> gest.getDipendenteById("f29c8b41-6e3a-4d19-9c52-8a71b04e3d28"));
    }

    @Test
    @DisplayName("Ricerca del progetto sulla base di un id corretto")
    void getProgettoByIdTest(){
        when(proMock.getId()).thenReturn("f29c8b41-6e3a-4d19-9c52-8a71b04e3d28");
        when(proMock1.getId()).thenReturn("c51f83e7-904b-4a2c-8d6e-71b3f9a04e52");
        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);

        assertEquals(proMock, gest.getProgettobyId("f29c8b41-6e3a-4d19-9c52-8a71b04e3d28"));
    }

    @Test
    @DisplayName("Ricerca del progetto sulla base di un id non esistente")
    void getProgettoByIdErratoTest(){
        when(proMock.getId()).thenReturn("f29c8b41-6e3a-4d19-9c52-8a71b04e3d28");
        when(proMock1.getId()).thenReturn("c51f83e7-904b-4a2c-8d6e-71b3f9a04e52");
        gest.aggiungiProgetto(proMock);
        gest.aggiungiProgetto(proMock1);

        assertThrows(ProgettoNotFoundException.class, ()-> gest.getProgettobyId("19a7d4c0-5e28-4b6f-9301-84c6e2f5b7d9"));
    }

    @Test
    @DisplayName("Assegnazione fallita perché il progetto è ANNULLATO")
    void assegnaProgettoAnnullatoTest(){
        when(proMock.getStato()).thenReturn(ANNULLATO);
        gest.aggiungiDipendente(dipMock);
        gest.aggiungiProgetto(proMock);

        assertThrows(AssegnazioneNonValidaException.class, ()->gest.assegna(dipMock,proMock, 1, "sviluppatore"));
        verify(dipMock, times(0)).addAssegnazioni(any());
    }

    @Test
    @DisplayName("Dipendenti per reparto sviluppo")
    void getDipendentiPerRepartoTest(){
        when(dipMock.getReparto()).thenReturn("sviluppo");
        when(dipMock1.getReparto()).thenReturn("consulenza");
        when(dipMock2.getReparto()).thenReturn("sviluppo");

        gest.aggiungiDipendente(dipMock);
        gest.aggiungiDipendente(dipMock1);
        gest.aggiungiDipendente(dipMock2);
        gest.aggiungiDipendente(dipMock3);

        List<Dipendente> listDip = gest.getDipendentiPerReparto("consulenza");
        assertTrue(listDip.contains(dipMock1));
        assertEquals(1, listDip.size());
    }

    @ParameterizedTest
    @MethodSource
    @DisplayName("Test parametrizzato per getDipendentiPerRepart con più input")
    void getDipendentiPerRepartoParametrizzatoTest(String reparto, Integer risultati, Class<? extends Exception> eccezione){
        if(eccezione == null){
            when(dipMock.getReparto()).thenReturn("sviluppo");
            when(dipMock1.getReparto()).thenReturn("consulenza");
            when(dipMock2.getReparto()).thenReturn("sviluppo");

            gest.aggiungiDipendente(dipMock);
            gest.aggiungiDipendente(dipMock1);
            gest.aggiungiDipendente(dipMock2);
            List<Dipendente> listDip = gest.getDipendentiPerReparto(reparto);
            assertEquals(risultati, listDip.size());
        } else{
            assertThrows(IllegalArgumentException.class, ()->gest.getDipendentiPerReparto(reparto));
        }
    }

    private static Stream<Arguments> getDipendentiPerRepartoParametrizzatoTest(){
        return Stream.of(
                Arguments.of(null, null, IllegalArgumentException.class),
                Arguments.of("", null, IllegalArgumentException.class),
                Arguments.of("sviluppo", 2, null),
                Arguments.of("consulenza", 1, null),
                Arguments.of("testing", 0, null)
        );
    }


    private List<Assegnazione> setAssegnazioni(Dipendente dipMock){
        List<Assegnazione> assegnMock = new ArrayList<>();
        when(dipMock.getAssegnazioni()).thenReturn(assegnMock);
        doAnswer(invocation -> {
            assegnMock.add(invocation.getArgument(0));
            return null;
        }).when(dipMock).addAssegnazioni(any(Assegnazione.class));

        return assegnMock;
    }
}

