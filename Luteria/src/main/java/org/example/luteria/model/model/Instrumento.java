package org.example.luteria.model.model;

import org.example.luteria.model.utils.Validaciones;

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
        Validaciones.validarTexto(nombre,"nombre");
        this.nombre = nombre;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        Validaciones.validarTexto(marca,"marca");
        this.marca = marca;
    }

    public int getAnioFabricacion() {
        return anioFabricacion;
    }

    public void setAnioFabricacion(int anioFabricacion) {
        Validaciones.validarAnio(anioFabricacion);
        this.anioFabricacion = anioFabricacion;
    }

    public int getGradoDeterioro() {
        return gradoDeterioro;
    }

    public void setGradoDeterioro(int gradoDeterioro) {
        Validaciones.validarDeterioro(gradoDeterioro);
        this.gradoDeterioro = gradoDeterioro;
    }

    public String getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(String fechaIngreso) {
        this.fechaIngreso = Validaciones.validarFecha(fechaIngreso);
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        Validaciones.validarTexto(estado,"estado");
        this.estado = estado;
    }

    public String getRutCliente() {
        return rutCliente;
    }

    public void setRutCliente(String rutCliente) {
        this.rutCliente = Validaciones.validarRut(rutCliente);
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
