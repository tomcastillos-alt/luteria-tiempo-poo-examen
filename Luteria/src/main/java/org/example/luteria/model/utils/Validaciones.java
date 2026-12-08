package org.example.luteria.model.utils;


import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.regex.Pattern;

public class Validaciones {
    private Validaciones(){
    }

    private static final Pattern EMAIL = Pattern.compile("(?=.{1,254}\\z)(?=.{1,64}@)"
            + "[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[A-Za-z0-9!#$%&'*+/=?^_`{|}~-]+)*"
            + "@(?:[A-Za-z0-9](?:[A-Za-z0-9-]{0,61}[A-Za-z0-9])?\\.)+"
            + "(?:[A-Za-z]{2,63}|xn--[A-Za-z0-9-]{2,59})");

    public static final DateTimeFormatter ENTRADA = DateTimeFormatter.ofPattern("d/M/uuuu").withResolverStyle(ResolverStyle.STRICT);
    public static final DateTimeFormatter SALIDA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private static final Pattern codigo = Pattern.compile("^LDT-\\d{2}-\\d{4}$");

    public static void validarTexto(String valor, String campo){
        if (valor == null || valor.trim().isBlank()){
            throw new IllegalArgumentException("El campo " + campo + " es obligatorio, se debe de completar antes de guardar");
        }
    }

    public static void validarAnio(int anio){
        if (anio < 1700 || anio > 2026){
            throw new IllegalArgumentException("El año de fabricación debe estar entre 1700 y 2026");
        }
    }

    public static void validarDeterioro(int deterioro){
        if (deterioro < 1 || deterioro > 5){
            throw new IllegalArgumentException("El grado de deterioro debe ser un entero entre 1 y 5");
        }
    }

    public static void validarRango (int valor,int min, int max, String campo){
        if (valor < min || valor > max){
            throw new IllegalArgumentException("El valor de " + campo + " debe estar entre " + min + " y " + max);
        }
    }

    public static String validarTelefono(String telefono){
        validarTexto(telefono,"teléfono");

        String tel = telefono.replaceAll("[\\s\\-()]","");
        if (!tel.matches("\\d{10}")){
            throw new IllegalArgumentException("el teléfono debe contener 10 dígitos");
        }
        return tel;
    }

    public static String validarRut(String rut){
        validarTexto(rut,"rut");

        String rutLimpio = rut.replaceAll("[.\\-\\s]", "").toUpperCase();
        if (!rutLimpio.matches("\\d{6,8}[0-9K]")){
            throw new IllegalArgumentException("formato rut invalido");
        }
        return rutLimpio;
    }

    public static void validarCorreo(String correo){
        validarTexto(correo,"correo");

        if (!EMAIL.matcher(correo.trim()).matches()){
            throw new IllegalArgumentException("correo invalido");
        }
    }

    public static String validarFecha(String fecha){
        validarTexto(fecha,"fecha ingreso");

        String fechaLimpio = fecha.trim().replaceAll("[.\\-.]", "/");
        try {
            LocalDate fechaValido = LocalDate.parse(fechaLimpio,ENTRADA);
            return fechaValido.format(SALIDA);
        }catch (DateTimeParseException e){
            throw new IllegalArgumentException("la fecha es invalida");
        }
    }


    public static String validarCodigo(String valor){
        validarTexto(valor, "código");

        String valorLimpio = valor.trim().toUpperCase();
        if (!codigo.matcher(valorLimpio).matches()){
            throw new IllegalArgumentException("El código debe tener formato LDT-AA-NNNN, por ejemplo LDT-26-0014");
        }
        return valorLimpio;
    }

    private static int configurarEstado(String estado){
        validarTexto(estado, "estado");

        return switch (estado.trim().toUpperCase()) {
            case "INGRESADO A DIAGNÓSTICO"   -> 1;
            case "EN RESTAURACIÓN ARTESANAL" -> 2;
            case "EN AFINACIÓN Y PRUEBAS"    -> 3;
            case "DEVUELTO AL CUSTODIO"      -> 4;
            default -> throw new IllegalArgumentException("estado desconocido: "+ estado);
        };
    }

    public static void validarEstado(String estadoActual, String estadoNuevo){
        int actual = configurarEstado(estadoActual);
        int nuevo = configurarEstado(estadoNuevo);

        if (nuevo < actual ){
            throw new IllegalArgumentException("no puedes volver de estado "+ estadoActual+ " a "+ estadoNuevo);
        }

        if (nuevo > actual + 1){
            throw new IllegalArgumentException("no se puede saltar fases, solo puedes avanzar al siguiente");
        }
    }
    ///me equivoqué en el commit lmao
}
