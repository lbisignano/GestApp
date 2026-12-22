package it.sabanet.service.strategy.impl;

import it.sabanet.model.entity.Dipendente;
import it.sabanet.model.entity.Progetto;
import it.sabanet.repository.DipendenteRepository;
import it.sabanet.service.strategy.ReportStrategy;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

@Component(value="csv")
public class ReportCsvStrategy implements ReportStrategy {

    private final DipendenteRepository repo;

    public ReportCsvStrategy(DipendenteRepository repoDip){
        this.repo = repoDip;
    }

    public void genera(List<Progetto> progetti) throws IOException {
        StringBuilder str = new StringBuilder();
        str.append("Progetto; Nome; Cognome; Ore\n");

        progetti.forEach(progetto -> {
            List<Dipendente> listDip = repo.findDipendentiDiProgetto(progetto.getId());
            listDip.forEach(d ->
            {
                str.append(d.getNome() + "; " + d.getCognome() + "; " + d.getRuolo() + "; " + repo.findOreAllocateByDipendenteId(d.getId(), progetto.getId())+"\n");
            });
        });
        Files.write(Paths.get("report.csv"),str.toString().getBytes(StandardCharsets.UTF_8));
    }
}
