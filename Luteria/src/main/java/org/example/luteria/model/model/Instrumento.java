package org.example.luteria.model.model;

import org.example.luteria.model.utils.Validaciones;

public abstract class Instrumento implements Restaurable {

    public enum TipoInstrumento {
        CUERDA("Cuerda"),
        VIENTO("Viento"),
        PERCUSION("Percusión");

        private final String descripcion;

        TipoInstrumento(String descripcion) {
            this.descripcion = descripcion;
        }

        public String getDescripcion() {
            return descripcion;
        }

        @Override
        public String toString() {
            return descripcion;
        }
    }

    private final String codigo;
    private String nombre;
    private String marca;
    private int anioFabricacion; // 1700 a 2026
    private int gradoDeterioro; // 1 A 5
    private String fechaIngreso; // YY/MM/AAAA
    private Validaciones.ConfigurarEstado estado = Validaciones.ConfigurarEstado.INGRESADO;
    private String rutCliente;

    protected Instrumento(String codigo, String nombre, String marca, int anioFabricacion, int gradoDeterioro, String fechaIngreso, String rutCliente) {
        this.codigo = Validaciones.validarCodigo(codigo);
        setNombre(nombre);
        setMarca(marca);
        setAnioFabricacion(anioFabricacion);
        setGradoDeterioro(gradoDeterioro);
        setFechaIngreso(fechaIngreso);
        setRutCliente(rutCliente);
    }


    public String getCodigo() {
        return codigo;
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
        return estado.getDescripcion();
    }

    public void setEstado(String nuevoEstado) {
        this.estado = this.estado.validarEstado(nuevoEstado);
    }

    public void cargarEstado(String estadoBd) {
        this.estado = Validaciones.ConfigurarEstado.configurar(estadoBd);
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

    public void restaurarEstado(String estado) {
        this.estado = Validaciones.ConfigurarEstado.configurar(estado);
    }
}
