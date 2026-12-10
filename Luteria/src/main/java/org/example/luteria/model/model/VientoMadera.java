package org.example.luteria.model.model;

import org.example.luteria.model.utils.Validaciones;

public class VientoMadera extends Instrumento{
    private static final int COSTO_BASE = 220000;
    private static final int VALOR_MINUTO = 950;
    private static final int FACTOR_ANTIGUEDAD = 2200;
    private static final int FACTOR_DETERIORO = 48000;
    private static final int MINUTO = 240;

    public enum TipoLlave {
        BOEHM("Boehm"),
        ALEMAN("Aleman"),
        SIMPLE("Simple");
        private final String descripcion;

        TipoLlave(String descripcion){
            this.descripcion = descripcion;
        }


        public String getDescripcion() {
            return descripcion;
        }

        public static TipoLlave configurar(String valor){
            Validaciones.validarTexto(valor,"sistema de llave");

            String tipo = valor.trim().toLowerCase();
            for (TipoLlave e: values()){
                if (e.descripcion.equalsIgnoreCase(tipo)){
                    return e;
                }
            }
            throw new IllegalArgumentException("el sistema de llave debe ser boehm, alemán o simple");
        }
    }

    private TipoLlave sisteLlave; //boehm, alemán y simple
    private int numLlave; // 0 a 25

    public VientoMadera(String codigo, String nombre, String marca, int anioFabricacion, int gradoDeterioro, String fechaIngreso, String estado, String rutCliente, String sisteLlave, int numLlave) {
        super(codigo, nombre, marca, anioFabricacion, gradoDeterioro, fechaIngreso, estado, rutCliente);
        setSisteLlave(sisteLlave);
        setNumLlave(numLlave);
    }

    public String getSisteLlave() {
        return sisteLlave.getDescripcion();
    }

    //para el comboBox
    public void setSisteLlave(TipoLlave sisteLlave) {
        if (sisteLlave == null) {
            throw new IllegalArgumentException("El parche es obligatorio");
        }
        this.sisteLlave = sisteLlave;
    }

    //para el constructor
    public void setSisteLlave(String sisteLlave) {
        this.sisteLlave = TipoLlave.configurar(sisteLlave);
    }

    public int getNumLlave() {
        return numLlave;
    }

    public void setNumLlave(int numLlave) {
        Validaciones.validarRango(numLlave,0,25,"numero de llave");
        this.numLlave = numLlave;
    }

    @Override
    public int calcularCostoRestauracion() {
        int a = getAntiguedad();
        int d = getGradoDeterioro();
        return COSTO_BASE + (a*FACTOR_ANTIGUEDAD)+(d*FACTOR_DETERIORO)+(MINUTO*VALOR_MINUTO);
    }

    @Override
    public String obtenerResumenTecnico() {
        return "Tipo de instrumento: Viento madera"+
                "\nNombre: "+getNombre()+"\nMarca: "+getMarca()+"\nAño fabricación: "+getAnioFabricacion()+
                "\nGrado de deterioro: "+getGradoDeterioro()+"\nFecha de ingreso: "+getFechaIngreso()+"\nEstado: "+getEstado()+
                "\nSistema de llave: "+getSisteLlave()+"\nNumero de llave: "+getNumLlave();
    }
}
