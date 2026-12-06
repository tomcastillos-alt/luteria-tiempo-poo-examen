package org.example.luteria.model.model;

public abstract class Instrumento implements Restaurable {
    private String codigo;
    private String nombre;
    private String marca;
    private int anioFabricacion; // 1700 a 2026
    private int gradoDeterioro; // 1 A 5
    private String fechaIngreso; // YY/MM/AAAA
    private String estado;
    private String rutCliente;

    protected Instrumento(String codigo, String nombre, String marca, int anioFabricacion, int gradoDeterioro, String fechaIngreso, String estado, String rutCliente) {
        setCodigo(codigo);
        setNombre(nombre);
        setMarca(marca);
        setAnioFabricacion(anioFabricacion);
        setGradoDeterioro(gradoDeterioro);
        setFechaIngreso(fechaIngreso);
        setEstado(estado);
        setRutCliente(rutCliente);
    }


    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        if ( codigo == null ||codigo.isBlank()){
            throw new IllegalArgumentException("el código no puede estar vacío");
        }
        this.codigo = codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        if ( nombre == null ||nombre.isBlank()){
            throw new IllegalArgumentException("el nombre no puede estar vacío");
        }
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        if ( marca == null ||marca.isBlank()){
            throw new IllegalArgumentException("el marca no puede estar vacío");
        }
        this.marca = marca;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        if ( anioFabricacion == 0 ){
            throw new IllegalArgumentException("el año de fabricación no puede estar vacío");
        }
        if (anioFabricacion < 1700 || anioFabricacion > 2026){
            throw new IllegalArgumentException("El año de fabricación no puede ser menor a 1700 o mayor a 2026");
        }
        this.anioFabricacion = anioFabricacion;
    }

    public int getGradoDeterioro() {
        return gradoDeterioro;
    }

    public void setGradoDeterioro(int gradoDeterioro) {
        if (gradoDeterioro == 0){
            throw new IllegalArgumentException("El grado de deterioro no puede estar vació");
        }
        if (gradoDeterioro < 1 || gradoDeterioro > 5){
            throw new IllegalArgumentException("El grado de deterioro no puede ser menor a 1 o mayor que 5");
        }
        this.gradoDeterioro = gradoDeterioro;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        if (fechaIngreso == null || fechaIngreso.isBlank()){
            throw new IllegalArgumentException("Fecha de ingreso no puede estar vacío");
        }
        this.fechaIngreso = fechaIngreso;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        if (estado == null || estado.isBlank()){
            throw new IllegalArgumentException("El estado no puede estar vació");
        }
        this.estado = estado;
    }

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        if (rutCliente == null || rutCliente.isBlank()){
            throw new IllegalArgumentException("El rut no puede estar vació");
        }
        this.rutCliente = rutCliente;
    }

    public int getAntiguedad(){
        return 2026 - this.anioFabricacion;
    }

    @Override
    public int calcularCostoRestauracion() {
        return 0;
    }

    @Override
    public String obtenerResumenTecnico() {
        return "";
    }
}
