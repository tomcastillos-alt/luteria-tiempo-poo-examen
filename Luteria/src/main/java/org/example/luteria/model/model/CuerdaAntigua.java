package org.example.luteria.model.model;

import org.example.luteria.model.utils.Validaciones;

public class CuerdaAntigua extends Instrumento{
    private static final int COSTO_BASE = 150000;
    private static final int VALOR_MINUTO = 700;
    private static final int FACTOR_ANTIGUEDAD = 1500;
    private static final int MINUTO = 180;

    public enum TipoEncordado {
        TRIPA("Tripa"),
        NYLON("Nylon"),
        ACERO("Acero");
        private final String descripcion;

        TipoEncordado(String descripcion){
            this.descripcion = descripcion;
        }


        public String getDescripcion() {
            return descripcion;
        }


        public static TipoEncordado configurar(String valor){
            Validaciones.validarTexto(valor,"encordado");

            String tipo = valor.trim().toLowerCase();
            for (TipoEncordado e: values()){
                if (e.descripcion.equalsIgnoreCase(tipo)){
                    return e;
                }
            }
            throw new IllegalArgumentException("El encordado debe ser nylon, tripa o acero");
        }
    }

    private TipoEncordado encordado; // (tripa, nylon,acero)
    private int numCuerdas; // 4 a 12

    public CuerdaAntigua(String codigo, String nombre, String marca, int anioFabricacion, int gradoDeterioro, String fechaIngreso, String estado, String rutCliente, String encordado, int numCuerdas) {
        super(codigo, nombre, marca, anioFabricacion, gradoDeterioro, fechaIngreso, estado, rutCliente);
        setEncordado(encordado);
        setNumCuerdas(numCuerdas);
    }



    public String getEncordado() {
        return encordado.getDescripcion();
    }

    //para el comboBox
    public void setEncordado(TipoEncordado encordado) {
        if (encordado == null) {
            throw new IllegalArgumentException("El encordado es obligatorio");
        }
        this.encordado = encordado;
    }

    //para el constructor
    public void setEncordado(String encordado) {
        this.encordado = TipoEncordado.configurar(encordado);
    }

    public int getNumCuerdas() {
        return numCuerdas;
    }

    public void setNumCuerdas(int numCuerdas) {
        Validaciones.validarRango(numCuerdas,4,12,"numero de cuerdas");
        this.numCuerdas = numCuerdas;
    }


    @Override
    public int calcularCostoRestauracion() {
        int a = getAntiguedad();
        int d = getGradoDeterioro();
        return COSTO_BASE + (a*FACTOR_ANTIGUEDAD*d)+(MINUTO*VALOR_MINUTO);
    }

    @Override
    public String obtenerResumenTecnico() {
        return "Tipo de instrumento: cuerda antigua"+
                "\nNombre: "+getNombre()+"\nMarca: "+getMarca()+"\nAño fabricación: "+getAnioFabricacion()+
                "\nGrado de deterioro: "+getGradoDeterioro()+"\nFecha de ingreso: "+getFechaIngreso()+"\nEstado: "+getEstado()+
                "\nTipo de encordado: "+getEncordado()+"\nNumero de cuerdas: "+getNumCuerdas();
    }
}
