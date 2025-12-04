package org.example;

public class PorteAdapter extends Peso {

    private IPorte porteConceito;

    public PorteAdapter(IPorte porteConceito) {
        this.porteConceito = porteConceito;
    }

    public String recuperarPorte() {
        if (this.getPeso() >= 25.0f)
            porteConceito.setPorte("Grande");
        else
        if (this.getPeso() >= 10.0f)
            porteConceito.setPorte("Medio");
        else
        if (this.getPeso() >= 0.0f)
            porteConceito.setPorte("Pequeno");
        else
            porteConceito.setPorte("Indefinido");

        return porteConceito.getPorte();
    }

    public void salvarPorte() {
        if (porteConceito.getPorte().equals("Grande"))
            this.setPeso(30.0f);
        else
        if (porteConceito.getPorte().equals("Medio"))
            this.setPeso(15.0f);
        else
        if (porteConceito.getPorte().equals("Pequeno"))
            this.setPeso(5.0f);
        else
            this.setPeso(0.0f);
    }
}