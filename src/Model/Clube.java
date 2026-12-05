package Model;

import javax.lang.model.type.IntersectionType;
import java.math.BigDecimal;
import java.time.LocalDate;

public class Clube {

    private Integer idClube;
    private String nome;
    private LocalDate dataFundacao;
    private String cidade;
    private BigDecimal saldoTransferencia;
    private String sigla;

    public Clube(Integer idClube,String nome,LocalDate dataFundacao,String cidade,BigDecimal saldoTransferencia,String sigla){
        this.idClube = idClube;
        this.nome = nome;
        this.dataFundacao = dataFundacao;
        this.cidade = cidade;
        this.saldoTransferencia = saldoTransferencia;
        this.sigla = sigla;
    }

    public Integer getIdClube() {
        return idClube;
    }

    public void setIdClube(Integer idClube) {
        this.idClube = idClube;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataFundacao() {
        return dataFundacao;
    }

    public void setDataFundacao(LocalDate dataFundacao) {
        this.dataFundacao = dataFundacao;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public BigDecimal getSaldoTransferencia() {
        return saldoTransferencia;
    }

    public void setSaldoTransferencia(BigDecimal saldoTransferencia) {
        this.saldoTransferencia = saldoTransferencia;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }
}
