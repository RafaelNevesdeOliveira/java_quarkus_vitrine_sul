package br.edu.fiap.vitrinesul.bootstrap;

import io.quarkus.runtime.StartupEvent;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.event.Observes;
import org.jboss.logging.Logger;

@ApplicationScoped
public class InicializadorVitrine {

    private static final Logger LOG = Logger.getLogger(InicializadorVitrine.class);

    void aoIniciar(@Observes StartupEvent evento) {

        LOG.info("Vitrine Sul | projeto da turma iniciado.");
    }
}
