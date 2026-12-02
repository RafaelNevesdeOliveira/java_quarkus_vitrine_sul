package br.edu.fiap.vitrinesul.extensao.runtime;

import io.quarkus.runtime.annotations.ConfigPhase;
import io.quarkus.runtime.annotations.ConfigRoot;
import io.smallrye.config.ConfigMapping;
import io.smallrye.config.WithDefault;

@ConfigMapping(prefix = "quarkus.vitrine-info")
@ConfigRoot(phase = ConfigPhase.RUN_TIME)
public interface VitrineInfoConfig {

    /** Nome apresentado à equipe de operação. */
    @WithDefault("vitrine-sul")
    String servico();

    /** Identifica o canal da instância, por exemplo catalogo ou campanha. */
    @WithDefault("catalogo")
    String canal();

    /** Ambiente informado pela instância do catálogo. */
    @WithDefault("homologacao")
    String ambiente();

    /** Região informada pela instância do catálogo. */
    @WithDefault("sao-paulo")
    String regiao();
}
