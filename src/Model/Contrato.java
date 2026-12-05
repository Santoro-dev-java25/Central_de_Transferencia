package Model;

import java.time.LocalDate;

    public class Contrato {


        private Integer idContrato;
        private Jogador jogador;
        private Clube clube;
        private LocalDate dataInicio;
        private LocalDate dataFimPrevista;


        public Contrato(Integer idContrato,Jogador jogador,Clube clube,LocalDate dataInicio,LocalDate dataFimPrevista){
            this.idContrato = idContrato;
            this.jogador = jogador;
            this.clube = clube;
            this.dataInicio = dataInicio;
            this.dataFimPrevista = dataFimPrevista;
        }

        public Integer getIdContrato() {
            return idContrato;
        }

        public void setIdContrato(Integer idContrato) {
            this.idContrato = idContrato;
        }

        public Jogador getJogador() {
            return jogador;
        }

        public void setJogador(Jogador jogador) {
            this.jogador = jogador;
        }

        public Clube getClube() {
            return clube;
        }

        public void setClube(Clube clube) {
            this.clube = clube;
        }

        public LocalDate getDataInicio() {
            return dataInicio;
        }

        public void setDataInicio(LocalDate dataInicio) {
            this.dataInicio = dataInicio;
        }

        public LocalDate getDataFimPrevista() {
            return dataFimPrevista;
        }

        public void setDataFimPrevista(LocalDate dataFimPrevista) {
            this.dataFimPrevista = dataFimPrevista;
        }
    }
