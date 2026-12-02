# Vitrine Sul da turma

Projeto Java da Aula 24 com as consultas do desafio, usado também na Aula 26 para estudar o build e as extensões do Quarkus. Use o JDK 25.0.2. O H2 roda em memória e carrega nove produtos de `src/main/resources/import.sql` ao iniciar.

## Executar

Importe o `pom.xml` no IntelliJ e execute [VitrineSulApplication.java](src/main/java/br/edu/fiap/vitrinesul/VitrineSulApplication.java) pelo botão ao lado de `main`. Pelo terminal, execute:

```sh
mvn quarkus:dev
```

No modo dev, abra [Dev UI](http://127.0.0.1:8080/q/dev-ui/) e confira o SQL no console depois de chamar uma rota.

## Consultas do catálogo

```sh
curl -i 'http://127.0.0.1:8080/api/produtos?categoria=AUDIO&precoMaximo=129.90&pagina=0&tamanho=3'
curl -i 'http://127.0.0.1:8080/api/produtos/SKU-101'
curl -i 'http://127.0.0.1:8080/api/produtos/disponiveis/AUDIO'
curl -i 'http://127.0.0.1:8080/api/produtos/menor-preco/AUDIO'
```

A lista de disponíveis de áudio tem cinco produtos. O menor preço entre itens com estoque é R$ 49,90, do SKU-106. Para uma categoria sem itens disponíveis, a lista responde HTTP 200 com `[]` e o destaque responde HTTP 404.

## Empacotar e executar

```sh
mvn package
java -jar target/quarkus-app/quarkus-run.jar
```
