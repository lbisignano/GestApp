package it.sabanet.service.impl;

import it.sabanet.dto.request.AssegnazioneRequest;
import it.sabanet.dto.request.DipendenteRequest;
import it.sabanet.dto.request.ProgettoRequest;
import it.sabanet.dto.response.AssegnazioneResponse;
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
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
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

    //metodi service dipendente
    public DipendenteResponse aggiungiDipendente(DipendenteRequest request){
        Dipendente d = toDipendenteEntity(request);

        Dipendente dipSalvato = dipendenteRepository.save(d);
        log.info("Aggiunto dipendente con id {}",dipSalvato.getId());
        return toDipendenteResponse(dipSalvato);
    }

    @Transactional
    public DipendenteResponse aggiornaDipendente(String id, DipendenteRequest request){
        String nome = request.getNome();
        String cognome = request.getCognome();
        String email = request.getEmail();
        String reparto = request.getReparto();
        String ruolo = request.getRuolo();
        dipendenteRepository.aggiornaDipendente(nome, cognome, email, reparto, ruolo, id);
        return toDipendenteResponse(dipendenteRepository.findById(id).orElseThrow(()-> new DipendenteNotFoundException("Il dipendente non esiste")));
    }

    @Override
    public void cancellaDipendente(String id) {
        Dipendente d = dipendenteRepository.findById(id).orElseThrow(()-> new DipendenteNotFoundException("Dipendente non trovato"));

        dipendenteRepository.delete(d);
    }


    public List<DipendenteResponse> getDipendenti(){
        return dipendenteRepository.findAll().stream()
                .map(this::toDipendenteResponse)
                .collect(Collectors.toList());
    }

    public List<DipendenteResponse> getDipendentiPerReparto(String reparto){
        if(reparto == null || reparto.isEmpty()){
            throw new IllegalArgumentException("Il reparto non può essere vuoto.");
        }
        List<DipendenteResponse> dipendenteList = dipendenteRepository.findByReparto(reparto).stream().map(this::toDipendenteResponse).collect(Collectors.toList());
        log.info("La ricerca di dipendenti del reparto {} ha prodotto {} risultati",reparto, dipendenteList.size());
        return dipendenteList;
    }

    public DipendenteResponse getDipendenteById(String id){
        if(id==null || id.isEmpty()){
            throw new IllegalArgumentException("L'id del dipendente non può essere vuoto.");
        }
        Dipendente d = dipendenteRepository.findById(id).orElseThrow(()->new DipendenteNotFoundException("L'id non corrisponde a nessun dipendente"));
        DipendenteResponse dip = toDipendenteResponse(d);
        log.info("La ricerca ha individuato il dipendente con id {}", dip.getId());
        return dip;
    }

    public List<DipendenteResponse> getDipendentiSenzaProgetti(){
        List<DipendenteResponse> listDip = dipendenteRepository.findDipendentiSenzaAssegnazioni().stream().map(this::toDipendenteResponse).collect(Collectors.toList());
        log.info("La ricerca di dipendenti senza progetti assegnati ha prodotto {} risultati.", listDip.size());
        return listDip;
    }

    public List<DipendenteResponse> getDipendentiDiProgetto(String id){
        if(!progettoRepository.existsById(id)){
            throw new ProgettoNotFoundException("Progetto non trovato");
        }

        List<Dipendente> dipendenti = dipendenteRepository.findByProgettoId(id);
        return dipendenti.stream().map(this::toDipendenteResponse).collect(Collectors.toList());
    }

    //metodi service progetto
    public ProgettoResponse aggiungiProgetto(ProgettoRequest request){
        Progetto p = toProgettoEntity(request);

        Progetto proSalvato = progettoRepository.save(p);
        log.info("Aggiunto progetto con id {}",p.getId());
        return toProgettoResponse(proSalvato);
    }

    public void eliminaProgetto(String id){
        Progetto p = progettoRepository.findById(id).orElseThrow(()-> new ProgettoNotFoundException("Progetto non trovato"));

        progettoRepository.delete(p);
    }

    @Transactional
    public ProgettoResponse aggiornaProgetto(String id, ProgettoRequest request){
        progettoRepository.aggiornaProgetto(request.getNome(), request.getDescrizione(), request.getDataInizio(),
                request.getDataFine(), request.getStato(), id);

        return toProgettoResponse(progettoRepository.findById(id).orElseThrow(()-> new ProgettoNotFoundException("Il progetto non esiste")));
    }

    @Transactional
    public ProgettoResponse aggiornaStatoProgetto(String id, ProgettoRequest request){
        if(!progettoRepository.existsById(id)){
            throw new ProgettoNotFoundException("Il progetto non esiste");
        }
        progettoRepository.aggiornaStato(request.getStato(), id);

        return toProgettoResponse(progettoRepository.findById(id).get());
    }


    public List<ProgettoResponse> getProgetti(){
        return progettoRepository.findAll().stream()
                .map(this::toProgettoResponse)
                .collect(Collectors.toList());
    }

    public List<ProgettoResponse> getProgettiInCorso(){
        List<ProgettoResponse> listPro = progettoRepository.findByStato(StatoProgetto.IN_CORSO).stream().map(this::toProgettoResponse).collect(Collectors.toList());
        log.info("La ricerca di progetti in corso ha prodotto {} risultati", listPro.size());
        return listPro;
    }

    public ProgettoResponse getProgettobyId(String id){
        if(id==null || id.isEmpty()){
            throw new IllegalArgumentException("L'id del progetto non può essere vuoto.");
        }
        Progetto pro = progettoRepository.findById(id).orElseThrow(()->new ProgettoNotFoundException("L'id non corrisponde a nessun progetto."));
        ProgettoResponse p = toProgettoResponse(pro);
        log.info("La ricerca ha individuato il progetto con id {}",p.getId());
        return p;
    }


    public List<ProgettoResponse> getProgettiConFiltro(StatoProgetto stato, LocalDate dtInizio, LocalDate dtFine, Integer minDipendenti){
        Specification<Progetto> spec = ProgettoRepository.ProgettoSpecification(stato, dtInizio, dtFine, minDipendenti);

        List<Progetto> progetti = progettoRepository.findAll(spec);

        return progetti.stream().map(this::toProgettoResponse).collect(Collectors.toList());
    }


    public List<ProgettoResponse> getProgettiDiDipendente(String id){
        if(!dipendenteRepository.existsById(id)){
            throw new ProgettoNotFoundException("Dipendente non trovato");
        }

        List<Progetto> progetti = progettoRepository.findByDipendenteId(id);
        return progetti.stream().map(this::toProgettoResponse).collect(Collectors.toList());
    }



    //metodi service su assegnazione
    @Transactional
    /*
    Il metodo assegna fa 4 chiamate al db e il risultato di alcune di queste come un id dipendente non esistente oppure
    provare ad assegnare lo stesso progetto al dipendente dovrebbe provocare un interruzione con un exception.
     */
    public AssegnazioneResponse assegna(AssegnazioneRequest request) throws AssegnazioneNonValidaException {
        if (request == null) {
            throw new IllegalArgumentException("La richiesta di assegnazione non può essere nulla.");
        }

        Dipendente d = dipendenteRepository.findById(request.getDipendenteId()).orElseThrow(()->new DipendenteNotFoundException("Il dipendente inserito non è stato trovato"));

        Progetto p = progettoRepository.findById(request.getProgettoId()).orElseThrow(()->new ProgettoNotFoundException("Il progetto inserito non è stato trovato"));

        if (p.getStato() == StatoProgetto.ANNULLATO || p.getStato() == StatoProgetto.COMPLETATO) {
            throw new AssegnazioneNonValidaException("Il progetto non è più in sviluppo.");
        }

        Assegnazione esistente = assegnazioneRepository.findByDipendenteIdAndProgettoId(d.getId(), p.getId());
        if (esistente != null) {
            throw new AssegnazioneNonValidaException("Il dipendente è già assegnato al progetto, con id assegnazione", esistente.getId());
        }

        Integer ore = request.getOreAllocate();
        if (ore == null) {
            log.warn("Non è stato inserito un numero di ore assegnate al dipendente.");
            ore = 0;
        } else if (ore < 0) {
            log.warn("Il numero di ore inserito è minore di 0.");
            ore = 0;
        }

        String ruolo = request.getRuoloNelProgetto();
        if (ruolo == null || ruolo.isEmpty()) {
            log.warn("Non è stato inserito il ruolo del dipendente nel progetto.");
        }

        Assegnazione a = Assegnazione.builder()
                .dipendente(d)
                .progetto(p)
                .oreAllocate(ore)
                .ruoloNelProgetto(ruolo)
                .build();

        Assegnazione salvata = assegnazioneRepository.save(a);
        d.addAssegnazione(salvata);
        p.addAssegnazione(salvata);

        log.info("Assegnato il progetto {} al dipendente {}", p.getId(), d.getId());
        return toAssegnazioneResponse(salvata);
    }

    public void eliminaAssegnazione(String id) throws AssegnazioneNonValidaException {
        Assegnazione a = assegnazioneRepository.findById(id).orElseThrow(()-> new AssegnazioneNonValidaException("Assegnazione non trovata"));
        assegnazioneRepository.delete(a);
    }


    @Transactional
    /*
    Il metodo fa 2 chiamate al db. Se l'id inserito non viene trovato allora hibernate non prosegue.
     */
    public Integer getTotaleOrePer(String dipendenteId){
        if(dipendenteId == null || dipendenteId.isEmpty()){
            throw new IllegalArgumentException("L'id non è corretto.");
        }
        Dipendente d = dipendenteRepository.findById(dipendenteId).orElseThrow(()-> new DipendenteNotFoundException("L'id non corrisponde a nessun dipendente"));
        Integer totale = assegnazioneRepository.totaleOrePerDipendente(d);
        log.info("Numero di ore totale assegnate al dipendente {} : {}", d.getId(), totale);
        return totale;
    }

    public ProgettoResponse getProgettoConPiuOre(){
        Progetto pro = assegnazioneRepository.progettoConPiuOre();
        if(pro == null){
            log.info("Ricerca del progetto con più ore non ha prodotto risultati");
        } else{
            log.info("Progetto con più ore assegnate individuato: {}",pro.getId());
        }
        return toProgettoResponse(pro);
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

    private AssegnazioneResponse toAssegnazioneResponse(Assegnazione a) {
        return AssegnazioneResponse.builder()
                .id(a.getId())
                .dipendenteId(a.getDipendente().getId())
                .progettoId(a.getProgetto().getId())
                .oreAllocate(a.getOreAllocate())
                .ruoloNelProgetto(a.getRuoloNelProgetto())
                .build();
    }

}
