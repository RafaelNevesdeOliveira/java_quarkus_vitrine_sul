package br.edu.fiap.vitrinesul.resource;

import br.edu.fiap.vitrinesul.service.FiltroInvalidoException;
import br.edu.fiap.vitrinesul.service.ProdutoService;
import jakarta.inject.Inject;
import jakarta.ws.rs.DefaultValue;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.QueryParam;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/produtos")
@Produces(MediaType.APPLICATION_JSON)
public class ProdutoResource {

    private final ProdutoService service;

    @Inject
    public ProdutoResource(ProdutoService service) {
        this.service = service;
    }

    @GET
    public Response buscar(@QueryParam("categoria") String categoria,
                           @QueryParam("precoMaximo") String precoMaximo,
                           @QueryParam("pagina") @DefaultValue("0") String pagina,
                           @QueryParam("tamanho") @DefaultValue("10") String tamanho) {

        try {

            return Response.ok(service.buscar(categoria, precoMaximo, pagina, tamanho)).build();
        } catch (FiltroInvalidoException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(new Erro(e.getMessage())).build();
        }
    }

    @GET
    @Path("/{sku}")
    public Response buscarPorSku(@PathParam("sku") String sku) {

        return service.buscarPorSku(sku)

                .map(produto -> Response.ok(produto).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND)
                        .entity(new Erro("Produto não encontrado."))
                        .build());
    }

    @GET
    @Path("/disponiveis/{categoria}")
    public Response buscarDisponiveis(@PathParam("categoria") String categoria) {
        // A busca por uma categoria sem itens continua sendo uma lista válida.
        return Response.ok(service.buscarDisponiveis(categoria)).build();
    }

    @GET
    @Path("/menor-preco/{categoria}")
    public Response buscarMenorPrecoDisponivel(@PathParam("categoria") String categoria) {
        // A rota representa um produto. O Optional vazio vira uma resposta 404.
        return service.buscarMenorPrecoDisponivel(categoria)
                .map(produto -> Response.ok(produto).build())
                .orElseGet(() -> Response.status(Response.Status.NOT_FOUND)
                        .entity(new Erro("Nenhum produto disponível para esta categoria."))
                        .build());
    }

    public record Erro(String mensagem) {
    }
}
