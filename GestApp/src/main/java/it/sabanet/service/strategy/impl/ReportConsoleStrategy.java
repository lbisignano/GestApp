package it.sabanet.service.strategy.impl;

import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import it.sabanet.repository.DipendenteRepository;
import it.sabanet.service.strategy.ReportStrategy;
import org.springframework.stereotype.Component;

import java.util.List;

@Component(value = "console")
public class ReportConsoleStrategy implements ReportStrategy {

    private final DipendenteRepository repo;

    public ReportConsoleStrategy(DipendenteRepository repoDip){
        this.repo = repoDip;
    }

    public void genera(List<Progetto> progetti) {
        progetti.forEach(progetto -> {
            System.out.println("Nome progetto: "+progetto.getNome());
            List<Dipendente> listDip = repo.findDipendentiDiProgetto(progetto.getId());
            listDip.forEach(d ->
            {
                System.out.println("Nome: "+d.getNome()+
                        ", Cognome: "+d.getCognome()+
                        ", Reparto: "+d.getReparto()+
                        ", Ruolo: "+d.getRuolo()+
                        ", Ore assegnate: "+repo.findOreAllocateByDipendenteId(d.getId(), progetto.getId()));
            });
        });
    }
}
