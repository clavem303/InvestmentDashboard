package tech.clavem303.recursos;

import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import tech.clavem303.servicos.ServicoDeSimulacao;
import tech.clavem303.transferencia.HistoricoDeSimulacao;
import tech.clavem303.transferencia.RequisicaoDaSimulacao;
import tech.clavem303.transferencia.RespostaDaSimulacao;
import tech.clavem303.transferencia.SimulacaoAgrupada;

import java.util.List;

@Path("/")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class RecursoDeSimulacaoDeInvestimento {

    @Inject
    ServicoDeSimulacao servico;

    @POST
    @Path("simular-investimento")
    public Response simular(RequisicaoDaSimulacao requisicao) {
        RespostaDaSimulacao resposta = servico.simular(requisicao);
        return Response.ok(resposta).build();
    }

    @GET
    @Path("simulacoes")
    public Response buscarHistorico() {
        List<HistoricoDeSimulacao> historico = servico.buscarTodasSimulacoes();
        return Response.ok(historico).build();
    }

    @GET
    @Path("simulacoes/por-produto-dia")
    public Response relatorio() {
        List<SimulacaoAgrupada> resumo = servico.buscarRelatorioDiario();
        return Response.ok(resumo).build();
    }
}
