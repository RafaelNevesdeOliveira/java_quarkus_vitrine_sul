# Vitrine Sul da turma

A filial que atende o canal de campanha precisa informar seu nome de serviço e seu canal. A proposta é publicar essa identificação em `GET /q/vitrine` por meio de uma extensão reutilizável. O catálogo continua servindo os mesmos produtos do H2.

Use a branch `aula-26` e o JDK **25.0.2**. Importe o `pom.xml` da raiz no IntelliJ para enxergar os três módulos. Se o projeto veio da Aula 24, recarregue o Maven após trocar de branch.

## Os módulos da Aula 26

| Módulo | O que contém |
| --- | --- |
| `app` | Catálogo com Quarkus REST, Panache e H2. Seu POM declara `vitrine-info`. |
| `extensao/runtime` | Configuração e recorder da extensão. O plugin Maven gera o descritor que aponta para o módulo de build. |
| `extensao/deployment` | Processador da extensão. As etapas executadas na augmentation produzem itens para o build. |

## Rodar a base

Na raiz, instale os módulos no repositório Maven local. Depois inicie a aplicação em modo dev pelo terminal do IntelliJ ou pelo painel Maven do módulo da aplicação.

```sh
mvn install
mvn -f app/pom.xml quarkus:dev
```

Em outro terminal:

```sh
curl -i 'http://127.0.0.1:8080/api/produtos/SKU-101'
curl -i 'http://127.0.0.1:8080/q/vitrine'
```

O SKU responde com HTTP 200. Na estrutura inicial, a rota operacional responde com HTTP 404. O log `Installed features` já contém `vitrine-info`, porque o módulo de build foi localizado.

## Prática de implementação da rota original

1. No [processador de deployment](extensao/deployment/src/main/java/br/edu/fiap/vitrinesul/extensao/deployment/VitrineInfoProcessor.java), registre uma rota GET relativa à raiz dos endpoints operacionais. A preparação do handler deve acontecer no início do processo. Para outros métodos, devolva HTTP 405 com `Allow: GET`.
2. No [recorder de runtime](extensao/runtime/src/main/java/br/edu/fiap/vitrinesul/extensao/runtime/VitrineInfoRecorder.java), leia os valores previstos em [VitrineInfoConfig](extensao/runtime/src/main/java/br/edu/fiap/vitrinesul/extensao/runtime/VitrineInfoConfig.java) e monte uma resposta JSON com os campos `servico` e `canal`.
3. Valide a resposta HTTP 200 com o nome `vitrine-sul` e o canal `catalogo`. Reinicie com `-Dquarkus.vitrine-info.canal=campanha` e confirme que o campo muda. Repita a consulta de SKU para provar que o catálogo continua funcionando.

Depois de alterar os módulos da extensão, pare o modo dev, rode `mvn install` na raiz e inicie a aplicação de novo.

## Dados e configuração para o desenho da Aula 26

As duas rotas da atividade são propostas de arquitetura. Compare a configuração da rota de ambiente com a consulta da rota de destaque.

| Propriedade em `app/src/main/resources/application.properties` | Valor inicial | O que representa |
| --- | --- | --- |
| `quarkus.vitrine-info.ambiente` | `homologacao` | Ambiente da instância |
| `quarkus.vitrine-info.regiao` | `sao-paulo` | Região da instância |

A extensão já mapeia as duas chaves em `VitrineInfoConfig`. No desenho da rota de ambiente, mostre a leitura na inicialização e a mudança de `ambiente` para `treinamento` ao reiniciar, com a mesma região. Para a rota de destaque, o estoque e o preço vêm da tabela `produto`.

### Criar e carregar a tabela por SQL

O arquivo [import.sql](app/src/main/resources/import.sql) cria a tabela `produto` se ela ainda estiver ausente e carrega os nove produtos de exemplo. A aplicação já executa o arquivo ao iniciar. A carga pode ser reaplicada, porque usa o código do produto como chave.

Para praticar no terminal com uma base separada da aplicação, execute na raiz:

```sh
mvn package
java -cp app/target/quarkus-app/lib/main/com.h2database.h2-*.jar \
  org.h2.tools.Shell -url 'jdbc:h2:file:./app/target/aula26-sql' -user sa -password ''
```

No console do H2, execute a criação e a carga, depois confira o destaque:

```sql
RUNSCRIPT FROM 'app/src/main/resources/import.sql' CHARSET 'UTF-8';

SELECT sku, nome, preco
FROM produto
WHERE categoria = 'AUDIO' AND estoque > 0
ORDER BY preco, sku
FETCH FIRST 1 ROW ONLY;
```

A consulta de `AUDIO` devolve o `SKU-106`, que custa R$ 49,90. Com `GAMES`, o resultado é vazio. O banco usado pela aplicação continua em memória e recebe a carga quando ela inicia.

## Executar o JAR

```sh
mvn package
java -jar app/target/quarkus-app/quarkus-run.jar
```

As rotas da Aula 24 continuam em `/api/produtos`, inclusive `/disponiveis/AUDIO` e `/menor-preco/AUDIO`. O código e a configuração H2 estão em `app/src/main`.
