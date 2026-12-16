package it.sabanet.service.impl;

import it.sabanet.dto.request.DipendenteRequest;
import it.sabanet.dto.request.ProgettoRequest;
import it.sabanet.dto.response.DipendenteResponse;
import it.sabanet.dto.response.ProgettoResponse;
import it.sabanet.model.StatoProgetto;
import it.sabanet.model.entity.Assegnazione;
import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import it.sabanet.repository.AssegnazioneRepository;
import it.sabanet.repository.DipendenteRepository;
import it.sabanet.repository.ProgettoRepository;
import it.sabanet.service.GestAppService;
import it.sabanet.exception.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class GestAppServiceImpl implements GestAppService {
    private final DipendenteRepository dipendenteRepository;
    private final ProgettoRepository progettoRepository;
    private final AssegnazioneRepository assegnazioneRepository;

    private static final Logger log = LoggerFactory.getLogger(GestAppService.class);

    public GestAppServiceImpl(DipendenteRepository repoDip, ProgettoRepository repoPro, AssegnazioneRepository repoAss){
        this.dipendenteRepository = repoDip;
        this.progettoRepository = repoPro;
        this.assegnazioneRepository = repoAss;
    }

    public DipendenteResponse aggiungiDipendente(DipendenteRequest request){
        Dipendente d = toDipendenteEntity(request);

        Dipendente dipSalvato = dipendenteRepository.save(d);
        log.info("Aggiunto dipendente con id {}",dipSalvato.getId());
        return toDipendenteResponse(dipSalvato);
        }


    public ProgettoResponse aggiungiProgetto(ProgettoRequest request){
        Progetto p = toProgettoEntity(request);

        Progetto proSalvato = progettoRepository.save(p);
        log.info("Aggiunto progetto con id {}",p.getId());
        return toProgettoResponse(proSalvato);
    }

    public void assegna(Dipendente d, Progetto p, Integer ore, String ruolo) throws AssegnazioneNonValidaException {
        if(d==null){
            throw new IllegalArgumentException("Il dipendente non può essere nullo.");
        }

        if(p==null){
            throw new IllegalArgumentException("Il progetto non può essere nullo.");
        }

        if(!dipendenteRepository.existsById(d.getId())){
            throw new DipendenteNotFoundException("Dipendente non trovato.");
        }

        if(!progettoRepository.existsById(p.getId())){
            throw new ProgettoNotFoundException("Progetto non trovato.");
        }

        if(p.getStato() == StatoProgetto.ANNULLATO || p.getStato() == StatoProgetto.COMPLETATO){
            throw new AssegnazioneNonValidaException("Il progetto non è più in sviluppo.");
        }

        List<Assegnazione> assList = assegnazioneRepository.findAll().stream().filter(a-> a.getDipendente().equals(d)).collect(Collectors.toList());
        if(assList.stream().noneMatch(a -> a.getProgetto().equals(p))){
            if(ore == null){
                log.warn("Non è stato inserito un numero di ore assegnate al dipendente.");
                ore = 0;
            } else if(ore < 0){
                log.warn("Il numero di ore inserito è minore di 0.");
                ore = 0;
            }

            if(ruolo == null || ruolo.isEmpty()){
                log.warn("Non è stato inserito il ruolo del dipendente nel progetto.");
            }

            Assegnazione a = Assegnazione.builder()
                    .dipendente(d)
                    .progetto(p)
                    .oreAllocate(ore)
                    .ruoloNelProgetto(ruolo)
                    .build();
            assegnazioneRepository.save(a);
            d.addAssegnazione(a);

            log.info("Assegnato il progetto {} al dipendente {}", p.getId(), d.getId());
        } else{
            String id = assList.stream().filter(a -> a.getProgetto().equals(p)).findFirst().get().getId();
            throw new AssegnazioneNonValidaException("Il dipendente è già assegnato al progetto, con id assegnazione",id);
        }
    }


    public List<Dipendente> getDipendenti(){
        return dipendenteRepository.findAll();
    }

    public List<Progetto> getProgetti(){
        return progettoRepository.findAll();
    }

    public List<Dipendente> getDipendentiPerReparto(String reparto){
        if(reparto == null || reparto.isEmpty()){
            throw new IllegalArgumentException("Il reparto non può essere vuoto.");
        }
        List<Dipendente> dipendenteList = dipendenteRepository.findByReparto(reparto);
        log.info("La ricerca di dipendenti del reparto {} ha prodotto {} risultati",reparto, dipendenteList.size());
        return dipendenteList;
    }

    public List<Progetto> getProgettiInCorso(){
        List<Progetto> listPro = progettoRepository.findByStato(StatoProgetto.IN_CORSO);
        log.info("La ricerca di progetti in corso ha prodotto {} risultati", listPro.size());
        return listPro;
    }

    public List<Dipendente> getDipendentiSenzaProgetti(){
        List<Dipendente> listDip = dipendenteRepository.findDipendentiSenzaAssegnazioni();
        log.info("La ricerca di dipendenti senza progetti assegnati ha prodotto {} risultati.", listDip.size());
        return listDip;
    }

    public Integer getTotaleOrePer(Dipendente d){
        if(d == null){
            throw new IllegalArgumentException("Il dipendente non può essere nullo.");
        }
        if(!dipendenteRepository.existsById(d.getId())){
            throw new DipendenteNotFoundException("Dipendente non presente");
        }
        Integer totale = assegnazioneRepository.totaleOrePerDipendente(d);
        log.info("Numero di ore totale assegnate al dipendente {} : {}", d.getId(), totale);
        return totale;
    }

    public Progetto getProgettoConPiuOre(){
        Progetto pro = assegnazioneRepository.progettoConPiuOre();
        if(pro == null){
            log.info("Ricerca del progetto con più ore non ha prodotto risultati");
        } else{
            log.info("Progetto con più ore assegnate individuato: {}",pro.getId());
        }
        return pro;
    }

    public void stampaReport(){
        assegnazioneRepository.progettiInCorsoAssegnati().stream()
                .collect(Collectors.groupingBy(Assegnazione::getProgetto))
                .forEach((progetto, assegnazioni) ->{
                    System.out.println("Nome progetto: "+progetto.getNome()+ ", data inizio: "+progetto.getDataInizio());

                    assegnazioni.forEach( a ->
                            System.out.println("Nome: "+a.getDipendente().getNome()+", Cognome: "+a.getDipendente().getCognome()+", Reparto: "+a.getDipendente().getReparto()+", Ruolo: "+a.getDipendente().getRuolo()+", Ore assegnate: "+a.getOreAllocate())
                    );

                });
    }

    public Dipendente getDipendenteById(String id){
        if(id==null || id.isEmpty()){
            throw new IllegalArgumentException("L'id del dipendente non può essere vuoto.");
        }
        Dipendente dip = dipendenteRepository.findById(id).orElseThrow(()->new DipendenteNotFoundException("L'id non corrisponde a nessun dipendente."));
        log.info("La ricerca ha individuato il dipendente con id {}", dip.getId());
        return dip;
    }

    public Progetto getProgettobyId(String id){
        if(id==null || id.isEmpty()){
            throw new IllegalArgumentException("L'id del progetto non può essere vuoto.");
        }
        Progetto pro = progettoRepository.findById(id).orElseThrow(()->new ProgettoNotFoundException("L'id non corrisponde a nessun progetto."));
        log.info("La ricerca ha individuato il progetto con id {}",pro.getId());
        return pro;
    }

    public Dipendente toDipendenteEntity(DipendenteRequest request) {
        Dipendente d = Dipendente.builder()
                .nome(request.getNome())
                .cognome(request.getCognome())
                .email(request.getEmail())
                .reparto(request.getReparto())
                .ruolo(request.getRuolo())
                .build();

        return d;
    }

    public DipendenteResponse toDipendenteResponse(Dipendente d) {
        return DipendenteResponse.builder()
                .id(d.getId())
                .nome(d.getNome())
                .cognome(d.getCognome())
                .email(d.getEmail())
                .reparto(d.getReparto())
                .ruolo(d.getRuolo())
                .build();
    }

    public Progetto toProgettoEntity(ProgettoRequest request) {
        Progetto p = Progetto.builder()
                .nome(request.getNome())
                .descrizione(request.getDescrizione())
                .stato(request.getStato())
                .dataInizio(request.getDataInizio())
                .dataFine(request.getDataFine())
                .build();
        return p;
    }

    public ProgettoResponse toProgettoResponse(Progetto p) {
        return ProgettoResponse.builder()
                .id(p.getId())
                .nome(p.getNome())
                .descrizione(p.getDescrizione())
                .stato(p.getStato())
                .dataInizio(p.getDataInizio())
                .dataFine(p.getDataFine())
                .build();
    }

}
