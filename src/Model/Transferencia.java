package Model;

import java.time.LocalDate;

public class Transferencia {

    private final Proposta proposta;
    private final LocalDate dataConclusao;


    public Transferencia(Proposta proposta,LocalDate dataConclusao){
        this.proposta = proposta;
        this.dataConclusao = dataConclusao;
    }

    public Proposta getProposta() {
        return proposta;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

}
