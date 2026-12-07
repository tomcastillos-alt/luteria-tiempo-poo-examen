package org.example.luteria.model.model;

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
        if (tipoParche == null || tipoParche.isBlank()){
            throw new IllegalArgumentException("Tipo de parche no puede estar vació");
        }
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
        if (diametroCm < 20 || diametroCm > 80){
            throw new IllegalArgumentException("el diámetro debe ser mayor a 20 y menor a 80");
        }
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
        return "Tipo de instrumento: Percusion antigua"+
                "\nNombre: "+getNombre()+"\nMarca: "+getMarca()+"\nAño fabricación: "+getAnioFabricacion()+
                "\nGrado de deterioro: "+getGradoDeterioro()+"\nFecha de ingreso: "+getFechaIngreso()+"\nEstado: "+getEstado()+
                "\nTipo de parche: "+getTipoParche()+"\nDiámetro: "+getDiametroCm();
    }
}
