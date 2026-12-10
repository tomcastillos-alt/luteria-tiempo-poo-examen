package org.example.luteria.model.model;

import org.example.luteria.model.utils.Validaciones;

import java.util.regex.Pattern;

public class Cliente {

    private String rut;
    private String nombre;
    private String telefono;
    private String correo;
    private String direccion;

    public Cliente(String rut, String nombre, String telefono, String correo, String direccion) {
        setRut(rut);
        setNombre(nombre);
        setTelefono(telefono);
        setCorreo(correo);
        setDireccion(direccion);
    }


    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {

        this.rut = Validaciones.validarRut(rut);

    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        Validaciones.validarTexto(nombre,"nombre");
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = Validaciones.validarTelefono(telefono);
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        Validaciones.validarCorreo(correo);
        this.correo = correo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        Validaciones.validarTexto(direccion,"dirección");
        this.direccion = direccion;
    }

    @Override
    public String toString() {
        return "nombre=" + nombre + '\'' +
                "rut='" + rut;
    }
}
