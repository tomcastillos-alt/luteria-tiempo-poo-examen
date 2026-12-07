package org.example.luteria.model.model;

import org.example.luteria.model.utils.Validaciones;

public class PercusionAntigua extends Instrumento{
    private static final int COSTO_BASE = 100000;
    private static final int VALOR_MINUTO = 600;
    private static final int FACTOR_ANTIGUEDAD = 900;
    private static final int FACTOR_DETERIORO = 12000;
    private static final int MINUTO = 150;

    private String tipoParche; // (Cuero natural, Piel sintética o Membrana mixta
    private int diametroCm; // 20 a 80


    public PercusionAntigua(String codigo, String nombre, String marca, int anioFabricacion, int gradoDeterioro, String fechaIngreso, String estado, String rutCliente, String tipoParche, int diametroCm) {
        super(codigo, nombre, marca, anioFabricacion, gradoDeterioro, fechaIngreso, estado, rutCliente);
        setTipoParche(tipoParche);
        setDiametroCm(diametroCm);
    }

    public String getTipoParche() {
        return tipoParche;
    }

    public void setTipoParche(String tipoParche) {
        Validaciones.validarTexto(tipoParche,"tipo de parche");

        String parche = tipoParche.trim().toLowerCase();
        if (!parche.equals("cuero natural") && !parche.equals("piel sintetica") && !parche.equals("membrana mixta")){
            throw new IllegalArgumentException("El tipo de parche debe ser cuero natural, piel sintetica o membrana mixta");
        }
        this.tipoParche = parche;
    }

    public int getDiametroCm() {
        return diametroCm;
    }

    public void setDiametroCm(int diametroCm) {
        Validaciones.validarRango(diametroCm,20,80,"diámetro");
        this.diametroCm = diametroCm;
    }

    @Override
    public int calcularCostoRestauracion() {
        int a = getAntiguedad();
        int d = getGradoDeterioro();
        return COSTO_BASE + (a*FACTOR_ANTIGUEDAD)+(d*d*FACTOR_DETERIORO)+(MINUTO*VALOR_MINUTO);
    }


    @Override
    public String obtenerResumenTecnico() {
        return "Tipo de instrumento: Percusión antigua"+
                "\nNombre: "+getNombre()+"\nMarca: "+getMarca()+"\nAño fabricación: "+getAnioFabricacion()+
                "\nGrado de deterioro: "+getGradoDeterioro()+"\nFecha de ingreso: "+getFechaIngreso()+"\nEstado: "+getEstado()+
                "\nTipo de parche: "+getTipoParche()+"\nDiámetro: "+getDiametroCm();
    }
}
