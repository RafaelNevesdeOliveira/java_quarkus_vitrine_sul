package br.edu.fiap.vitrinesul.extensao.runtime;

import io.quarkus.runtime.RuntimeValue;
import io.quarkus.runtime.annotations.Recorder;
import io.vertx.core.Handler;
import io.vertx.ext.web.RoutingContext;

/** Ponto de partida para a implementação em aula. */
@Recorder
public class VitrineInfoRecorder {

    private final RuntimeValue<VitrineInfoConfig> configuracao;

    public VitrineInfoRecorder(RuntimeValue<VitrineInfoConfig> configuracao) {
        this.configuracao = configuracao;
    }

    public Handler<RoutingContext> criarHandler() {
        // TODO Aula 26: ler a configuração de runtime e montar a resposta JSON.
        throw new UnsupportedOperationException("Implemente o handler da Vitrine Info na aula.");
    }
}
