package org.example;

public class Pet {

    IPorte porte;
    PorteAdapter persistencia;

    public Pet() {
        porte = new Porte();
        persistencia = new PorteAdapter(porte);
    }

    public void setPorte(String conceito) {
        porte.setPorte(conceito);
        persistencia.salvarPorte();
    }

    public String getPorte() {
        return persistencia.recuperarPorte();
    }

    public float getPeso() {
        return persistencia.getPeso();
    }

}