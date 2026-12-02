package br.edu.fiap.vitrinesul.extensao.deployment;

import io.quarkus.deployment.annotations.BuildStep;
import io.quarkus.deployment.builditem.FeatureBuildItem;

/** A feature indica que o Quarkus já reconheceu o módulo de deployment. */
public class VitrineInfoProcessor {

    @BuildStep
    FeatureBuildItem identificarExtensao() {
        return new FeatureBuildItem("vitrine-info");
    }

    // TODO Aula 26: registrar a rota GET abaixo da raiz operacional.
    // A etapa de build deve delegar a criação do handler ao recorder em runtime.
}
