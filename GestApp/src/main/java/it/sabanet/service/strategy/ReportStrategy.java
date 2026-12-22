package it.sabanet.service.strategy;

import it.sabanet.model.entity.Progetto;

import java.io.IOException;
import java.util.List;

public interface ReportStrategy {
    void genera(List<Progetto> progetti) throws IOException;
}
