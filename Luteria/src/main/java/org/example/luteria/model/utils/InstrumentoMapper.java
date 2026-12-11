package org.example.luteria.model.utils;

import org.example.luteria.model.model.CuerdaAntigua;
import org.example.luteria.model.model.Instrumento;
import org.example.luteria.model.model.*;

import java.time.LocalDate;
import java.util.List;


public final class InstrumentoMapper {

    public record datos( String codigo, String nombre, String marca, String anio, int deterioro, LocalDate fechaIngreso,
                         String rutCliente, Instrumento.TipoInstrumento tipo, String encordado, String numCuerdas,
                         String sistemaLlaves, String numLlaves, String tipoParche, String diametro){
    }

    public static Instrumento construir(datos form,
                                        String codigoEnEdicion,
                                        String estadoActual,
                                        List<Instrumento> existentes) {
        if (form.rutCliente() == null || form.rutCliente().isBlank()) {
            throw new IllegalArgumentException("Debes seleccionar un cliente.");
        }
        if (form.tipo() == null) {
            throw new IllegalArgumentException("Debes seleccionar un tipo de instrumento.");
        }
        if (form.fechaIngreso() == null) {
            throw new IllegalArgumentException("La fecha de ingreso es obligatoria.");
        }

        String codigo = codigoEnEdicion != null ? codigoEnEdicion : form.codigo();
        if (codigo == null || codigo.isBlank()) {
            codigo = generarCodigo(existentes);
        }
        codigo = Validaciones.validarCodigo(codigo);

        String fecha = Validaciones.SALIDA.format(form.fechaIngreso());
        int anio = parseEntero(form.anio(), "año de fabricación");

        Instrumento instrumento = switch (form.tipo()) {
            case CUERDA -> {
                if (form.encordado() == null) {
                    throw new IllegalArgumentException("Debes seleccionar el tipo de encordado.");
                }
                yield new CuerdaAntigua(codigo, form.nombre(), form.marca(), anio,
                        form.deterioro(), fecha, form.rutCliente(), form.encordado(),
                        parseEntero(form.numCuerdas(), "número de cuerdas"));
            }
            case VIENTO -> {
                if (form.sistemaLlaves() == null) {
                    throw new IllegalArgumentException("Debes seleccionar el sistema de llaves.");
                }
                yield new VientoMadera(codigo, form.nombre(), form.marca(), anio,
                        form.deterioro(), fecha, form.rutCliente(), form.sistemaLlaves(),
                        parseEntero(form.numLlaves(), "número de llaves"));
            }
            case PERCUSION -> {
                if (form.tipoParche() == null) {
                    throw new IllegalArgumentException("Debes seleccionar el tipo de parche.");
                }
                yield new PercusionAntigua(codigo, form.nombre(), form.marca(), anio,
                        form.deterioro(), fecha, form.rutCliente(), form.tipoParche(),
                        parseEntero(form.diametro(), "diámetro"));
            }
        };

        if (estadoActual != null) {
            instrumento.restaurarEstado(estadoActual);
        }
        return instrumento;
    }

    public static String generarCodigo(List<Instrumento> existentes) {
        String prefijo = String.format("LDT-%02d-", LocalDate.now().getYear() % 100);
        int mayor = 0;
        for (Instrumento i : existentes) {
            String c = i.getCodigo();
            if (c.startsWith(prefijo)) {
                try {
                    mayor = Math.max(mayor, Integer.parseInt(c.substring(prefijo.length())));
                } catch (NumberFormatException ignored) {}
            }
        }
        return prefijo + String.format("%04d", mayor + 1);
    }

    private static int parseEntero(String valor, String campo) {
        try {
            return Integer.parseInt(valor == null ? "" : valor.trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo " + campo + " debe ser un número entero.");
        }
    }

    public static String mensajeError(IllegalArgumentException e) {
        return e.getMessage() == null ? "Revisa los datos ingresados." : e.getMessage();
    }
}



