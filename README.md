# Vitrine Sul | Aula 24 | Projeto inicial da turma

Base Maven para **JDK 25.0.2 e Quarkus 3.40.1.1**. Quarkus REST, Panache ORM e o driver H2 já estão declarados. O H2 em memória está configurado em `src/main/resources/application.properties`. Os pacotes já contêm os arquivos Java vazios. As anotações, campos, métodos e rotas serão implementados em aula.

## Abrir e rodar

1. Importe o `pom.xml` no IDE e selecione o JDK 25.0.2 para o Maven.
2. Na raiz do projeto, execute:

```sh
mvn -v
mvn quarkus:dev
```

3. Quando iniciar, abra [Dev UI](http://127.0.0.1:8080/q/dev-ui/). A rota do catálogo aparece depois que você implementar o Resource. Use Ctrl+C para encerrar.

### Quando a entidade Produto estiver pronta

O conjunto de dados desta prática está no arquivo SQL `dados/import.sql`. Ele espera uma entidade mapeada para a tabela `produto`, com ID numérico gerado pelo banco e as colunas `sku`, `nome`, `categoria`, `preco`, `estoque` e `custo`.

Copie `dados/import.sql` para `src/main/resources/import.sql` e troque `quarkus.hibernate-orm.sql-load-script=no-file` por `quarkus.hibernate-orm.sql-load-script=import.sql`. Reinicie o modo dev para acompanhar a carga dos nove produtos.

### Quando a rota estiver pronta

```sh
curl -i 'http://127.0.0.1:8080/api/produtos?categoria=AUDIO&precoMaximo=129.90'
```

O Word **Desafio da Vitrine Sul** propõe acrescentar o detalhe por SKU quando a busca base estiver funcionando. Depois da listagem e do detalhe, o Word **Desafio de consultas da Vitrine Sul** propõe mais duas buscas com Panache. O empacotamento local usa `mvn package` e `java -jar target/quarkus-app/quarkus-run.jar`.
