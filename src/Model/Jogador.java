package Model;

import Model.Enum.PeDominante;
import Model.Enum.Posicao;

import java.time.LocalDate;

public class Jogador {

    private Integer idJogador;
    private String nome;
    private LocalDate dataNascimento;
    private String nacionalidade;
    private Posicao posicao;
    private PeDominante peDominante;


    public Jogador(Integer idJogador,String nome,LocalDate dataNascimento,String nacionalidade,Posicao posicao,PeDominante peDominante){
        this.idJogador = idJogador;
        this.nome = nome;
        this.dataNascimento = dataNascimento;
        this.nacionalidade = nacionalidade;
        this.posicao = posicao;
        this.peDominante = peDominante;
    }


    public Integer getIdJogador() {
        return idJogador;
    }

    public void setIdJogador(Integer idJogador) {
        this.idJogador = idJogador;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public Posicao getPosicao() {
        return posicao;
    }

    public void setPosicao(Posicao posicao) {
        this.posicao = posicao;
    }

    public PeDominante getPeDominante() {
        return peDominante;
    }

    public void setPeDominante(PeDominante peDominante) {
        this.peDominante = peDominante;
    }
}
