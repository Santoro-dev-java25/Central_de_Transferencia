package Model;

import Model.Enum.StatusProposta;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Proposta {

    private Integer idProposta;
    private Clube clubeComprador;
    private Clube clubeVendedor;
    private Jogador jogador;
    private BigDecimal valorProposta;
    private LocalDate dataEnvio;
    private StatusProposta statusProposta;


    public Proposta(Integer idProposta,Clube clubeCompra,Clube clubeVenda,Jogador jogador,BigDecimal valorProposta,LocalDate datEnvio,StatusProposta statusProposta
    ){
        this.idProposta = idProposta;
        this.clubeComprador = clubeCompra;
        this.clubeVendedor = clubeVenda;
        this.jogador = jogador;
        this.valorProposta = valorProposta;
        this.dataEnvio = datEnvio;
        this.statusProposta = statusProposta;
    }

    public Integer getIdProposta() {
        return idProposta;
    }

    public void setIdProposta(Integer idProposta) {
        this.idProposta = idProposta;
    }

    public Clube getClubeCompra() {
        return clubeComprador;
    }

    public void setClubeCompra(Clube clubeCompra) {
        this.clubeComprador = clubeCompra;
    }

    public Clube getClubeVenda() {
        return clubeVendedor;
    }

    public void setClubeVenda(Clube clubeVenda) {
        this.clubeVendedor = clubeVenda;
    }

    public Jogador getJogador() {
        return jogador;
    }

    public void setJogador(Jogador jogador) {
        this.jogador = jogador;
    }

    public BigDecimal getValorProposta() {
        return valorProposta;
    }

    public void setValorProposta(BigDecimal valorProposta) {
        this.valorProposta = valorProposta;
    }

    public LocalDate getDataEnvio() {
        return dataEnvio;
    }

    public void setDataEnvio(LocalDate dataEnvio) {
        this.dataEnvio = dataEnvio;
    }

    public StatusProposta getStatusProposta() {
        return statusProposta;
    }

    public void setStatusProposta(StatusProposta statusProposta) {
        this.statusProposta = statusProposta;
    }
}
