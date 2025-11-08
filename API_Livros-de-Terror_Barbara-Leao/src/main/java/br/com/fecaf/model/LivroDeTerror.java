package br.com.fecaf.model;

public class LivroDeTerror {
    private String titulo, autor, pais, subgenero, editora, classificacao,  tipoTerror, status;
    private int ano;
    private long id;
    private double avaliacao;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getSubgenero() {
        return subgenero;
    }

    public void setSubgenero(String subgenero) {
        this.subgenero = subgenero;
    }

    public String getEditora() {
        return editora;
    }

    public void setEditora(String editora) {
        this.editora = editora;
    }

    public String getClassificacao() {
        return classificacao;
    }

    public void setClassificacao(String classificacao) {
        this.classificacao = classificacao;
    }

    public String getTipoTerror() {
        return tipoTerror;
    }

    public void setTipoTerror(String tipoTerror) {
        this.tipoTerror = tipoTerror;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    public double getAvaliacao() {
        return avaliacao;
    }

    public void setAvaliacao(double avaliacao) {
        this.avaliacao = avaliacao;
    }

    @Override
    public String toString() {
        return
                    "id=" + id + '\'' +
                    ", titulo=" + titulo + '\'' +
                    ", autor='" + autor + '\'' +
                    ", ano=" + ano + '\'' +
                    ", pais=" + pais + '\'' +
                    ", subgenero=" + subgenero + '\'' +
                    ", editora = " + editora + '\'' +
                    ", classificacao= " + classificacao + '\'' +
                    ", avaliacao= " + avaliacao + '\'' +
                    ", tipoTerror= " + tipoTerror + '\'' +
                    ", status= " + status;
    }
}
