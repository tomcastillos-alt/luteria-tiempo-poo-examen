package org.example.luteria.model.model;

public class VientoMadera extends Instrumento{
    private static final int COSTO_BASE = 220000;
    private static final int VALOR_MINUTO = 950;
    private static final int FACTOR_ANTIGUEDAD = 2200;
    private static final int FACTOR_DETERIORO = 48000;
    private static final int MINUTO = 240;

    private String sisteLlave; //boehm, alemán y simple
    private int numLlave; // 0 a 25

    public VientoMadera(String codigo, String nombre, String marca, int anioFabricacion, int gradoDeterioro, String fechaIngreso, String estado, String rutCliente, String sisteLlave, int numLlave) {
        super(codigo, nombre, marca, anioFabricacion, gradoDeterioro, fechaIngreso, estado, rutCliente);
        this.sisteLlave = sisteLlave;
        this.numLlave = numLlave;
    }

    public String getSisteLlave() {
        return sisteLlave;
    }

    public void setSisteLlave(String sisteLlave) {
        if (sisteLlave == null || sisteLlave.isBlank()){
            throw new IllegalArgumentException("El sistema de llava no puede estar vacio");
        }
        String sistema = sisteLlave.trim().toLowerCase();
        if (!sistema.equals("boehm") && !sistema.equals("aleman") && !sistema.equals("simple")){
            throw new IllegalArgumentException("el sistema de llave debe ser boehm, aleman o simple");
        }
        this.sisteLlave = sistema;
    }

    public int getNumLlave() {
        return numLlave;
    }

    public void setNumLlave(int numLlave) {
        if (numLlave < 0 || numLlave > 25){
            throw new IllegalArgumentException("el numero de llave debe ser mayor a 0 y menor a 25");
        }
        this.numLlave = numLlave;
    }

    @Override
    public int calcularCostoRestauracion() {
        int a = getAntiguedad();
        int b = getGradoDeterioro();
        return COSTO_BASE + (a*FACTOR_ANTIGUEDAD)+(b*FACTOR_DETERIORO)+(MINUTO*VALOR_MINUTO);
    }

    @Override
    public String obtenerResumenTecnico() {
        return "Tipo de instrumento: Viento madera"+
                "\nNombre: "+getNombre()+"\nMarca: "+getMarca()+"\nAño fabricación: "+getAnioFabricacion()+
                "\nGrado de deterioro: "+getGradoDeterioro()+"\nFecha de ingreso: "+getFechaIngreso()+"\nEstado: "+getEstado()+
                "\nSistema de llave: "+getSisteLlave()+"\nNumero de llave: "+getNumLlave();
    }
}
