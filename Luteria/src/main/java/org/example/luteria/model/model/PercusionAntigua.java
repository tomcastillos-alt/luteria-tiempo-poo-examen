package org.example.luteria.model.model;

import org.example.luteria.model.utils.Validaciones;

public class PercusionAntigua extends Instrumento{
    private static final int COSTO_BASE = 100000;
    private static final int VALOR_MINUTO = 600;
    private static final int FACTOR_ANTIGUEDAD = 900;
    private static final int FACTOR_DETERIORO = 12000;
    private static final int MINUTO = 150;

    public enum TipoParche {
        CUERO("Cuero natural"),
        PIEL("Piel sintetcia"),
        MEMBRANA("Membrana mixta");
        private final String descripcion;

        TipoParche(String descripcion){
            this.descripcion = descripcion;
        }


        public String getDescripcion() {
            return descripcion;
        }

        public static TipoParche configurar(String valor){
            Validaciones.validarTexto(valor,"parche");

            String tipo = valor.trim().toLowerCase();
            for (TipoParche e: values()){
                if (e.descripcion.equalsIgnoreCase(tipo)){
                    return e;
                }
            }
            throw new IllegalArgumentException("El tipo de parche debe ser cuero natural, piel sintética o membrana mixta");
        }
    }

    private TipoParche tipoParche; // (Cuero natural, Piel sintética o Membrana mixta
    private int diametroCm; // 20 a 80


    public PercusionAntigua(String codigo, String nombre, String marca, int anioFabricacion, int gradoDeterioro, String fechaIngreso, String estado, String rutCliente, String tipoParche, int diametroCm) {
        super(codigo, nombre, marca, anioFabricacion, gradoDeterioro, fechaIngreso, estado, rutCliente);
        setTipoParche(tipoParche);
        setDiametroCm(diametroCm);
    }

    public String getTipoParche() {
        return tipoParche.getDescripcion();
    }

    //para el comboBox
    public void setParche(TipoParche parche) {
        if (parche == null) {
            throw new IllegalArgumentException("El parche es obligatorio");
        }
        this.tipoParche = parche;
    }

    //para el constructor
    public void setTipoParche(String tipoParche) {
        this.tipoParche = TipoParche.configurar(tipoParche);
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
