package org.example.luteria.model.model;

public class CuerdaAntigua extends Instrumento{
    private static final int COSTO_BASE = 150000;
    private static final int VALOR_MINUTO = 700;
    private static final int FACTOR_ANTIGUEDAD = 1500;
    private static final int MINUTO = 180;


    private String encordado; // (tripa, nylon,acero)
    private int numCuerdas; // 4 a 12

    public CuerdaAntigua(String codigo, String nombre, String marca, int anioFabricacion, int gradoDeterioro, String fechaIngreso, String estado, String rutCliente, String encordado, int numCuerdas) {
        super(codigo, nombre, marca, anioFabricacion, gradoDeterioro, fechaIngreso, estado, rutCliente);
        setEncordado(encordado);
        setNumCuerdas(numCuerdas);
    }


    public String getEncordado() {
        return encordado;
    }

    public void setEncordado(String encordado) {
        if (encordado == null || encordado.isBlank()){
            throw new IllegalArgumentException("Encordado no puede estar vació");
        }
        String tipo = encordado.trim().toLowerCase();
        if (!tipo.equals("tripa") && !tipo.equals("nylon") && !tipo.equals("acero")){
            throw new IllegalArgumentException("debe ser entre nylon,tripa o acero ");
        }
        this.encordado = tipo;
    }

    public int getNumCuerdas() {
        return numCuerdas;
    }

    public void setNumCuerdas(int numCuerdas) {
        if (numCuerdas < 4 || numCuerdas > 12){
            throw new IllegalArgumentException("El numero de cuerdas no puede ser menor a 4 o mayor a 12");
        }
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
