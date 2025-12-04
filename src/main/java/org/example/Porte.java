package org.example;

public class Porte implements IPorte {

    private String descricao;

    @Override
    public String getPorte() {
        return this.descricao;
    }

    @Override
    public void setPorte(String porte) {
        this.descricao = porte;
    }
}