package org.example.luteria.model.dao;

import org.example.luteria.model.conexion.ConexionBDD;
import org.example.luteria.model.model.CuerdaAntigua;
import org.example.luteria.model.model.Instrumento;
import org.example.luteria.model.model.PercusionAntigua;
import org.example.luteria.model.model.VientoMadera;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcInstrumentoDao implements InstrumentoDao{

    private static final int TIPO_CUERDA = 1;
    private static final int TIPO_VIENTO = 2;
    private static final int TIPO_PERCUSION = 3;

    private static final String SQL_LISTAR = "SELECT * FROM INSTRUMENTO ORDER BY fec_ingreso_ins";
    private static final String SQL_INSERTAR = "INSERT INTO INSTRUMENTO(codigo, nombre, marca, anio_fabricacion, " +
            "grado_deterioro,fecha_ingreso, estado, rut_cliente, tipo_instrumento,encordado, num_cuerdas, " +
            "sist_llave, num_llave, tipo_parche, diametro_cm)" +
            "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR = "UPDATE INSTRUMENTO SET nombre = ?, marca = ?, anio_fabricacion = ?, " +
            "grado_deterioro = ?,fecha_ingreso = ?, estado = ?, rut_cliente = ?, tipo_instrumento = ?,encordado = ?, " +
            "num_cuerdas = ?,sist_llave = ?, num_llave = ?,tipo_parche = ?, diametro_cm = ?WHERE codigo = ?";

    private static final String SQL_ELIMINAR = "DELETE FROM INSTRUMENTO WHERE codigo = ?";

    @Override
    public List<Instrumento> obtenerTodos() throws PersistenciaException {
        List<Instrumento> carreteras = new ArrayList<>();
        try(Connection conn = ConexionBDD.getConnection(); PreparedStatement ps = conn.prepareStatement(SQL_LISTAR);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()){
                carreteras.add(mapear(rs));
            }

        }catch (SQLException e){
            throw new PersistenciaException("No se pudieron listar las carreteras: " + e.getMessage(), e);
        }
        return carreteras;
    }

    @Override
    public void insertar(Instrumento instrumento) throws PersistenciaException {
        try (Connection conn = ConexionBDD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERTAR)) {

            ps.setString(1, instrumento.getCodigo());
            ps.setString(2, instrumento.getNombre());
            ps.setString(3, instrumento.getMarca());
            ps.setInt(4, instrumento.getAnioFabricacion());
            ps.setInt(5, instrumento.getGradoDeterioro());
            ps.setString(6, instrumento.getFechaIngreso());
            ps.setString(7, instrumento.getEstado());
            ps.setString(8, instrumento.getRutCliente());

            if (instrumento instanceof CuerdaAntigua cuerda) {
                ps.setInt(9, TIPO_CUERDA);
                ps.setString(10, cuerda.getEncordado());
                ps.setInt(11, cuerda.getNumCuerdas());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.INTEGER);
            } else if (instrumento instanceof VientoMadera viento) {
                ps.setInt(9, TIPO_VIENTO);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.INTEGER);
                ps.setString(12, viento.getSisteLlave());
                ps.setInt(13, viento.getNumLlave());
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.INTEGER);
            } else if (instrumento instanceof PercusionAntigua percusion) {
                ps.setInt(9, TIPO_PERCUSION);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.INTEGER);
                ps.setString(14, percusion.getTipoParche());
                ps.setInt(15, percusion.getDiametroCm());

            } else {
                throw new SQLException("Tipo de instrumento no soportado: " + instrumento.getClass());
            }

            ps.executeUpdate();

        } catch (SQLException e) {
            throw new PersistenciaException("No se pudo insertar el instrumento: " + e.getMessage(), e);
        }
    }

    @Override
    public void actualizar(Instrumento instrumento) throws PersistenciaException {
        if (instrumento.getCodigo() == null || instrumento.getCodigo().isBlank()) {
            throw new PersistenciaException("No se puede actualizar un instrumento sin código.");
        }

        try (Connection conn = ConexionBDD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_ACTUALIZAR)) {

            ps.setString(1, instrumento.getNombre());
            ps.setString(2, instrumento.getMarca());
            ps.setInt(3, instrumento.getAnioFabricacion());
            ps.setInt(4, instrumento.getGradoDeterioro());
            ps.setString(5, instrumento.getFechaIngreso());
            ps.setString(6, instrumento.getEstado());
            ps.setString(7, instrumento.getRutCliente());

            if (instrumento instanceof CuerdaAntigua cuerda) {
                ps.setInt(9, TIPO_CUERDA);
                ps.setString(10, cuerda.getEncordado());
                ps.setInt(11, cuerda.getNumCuerdas());
                ps.setNull(12, Types.INTEGER);
                ps.setNull(13, Types.INTEGER);
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.INTEGER);
            } else if (instrumento instanceof VientoMadera viento) {
                ps.setInt(9, TIPO_VIENTO);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.INTEGER);
                ps.setString(12, viento.getSisteLlave());
                ps.setInt(13, viento.getNumLlave());
                ps.setNull(14, Types.VARCHAR);
                ps.setNull(15, Types.INTEGER);
            } else if (instrumento instanceof PercusionAntigua percusion) {
                ps.setInt(9, TIPO_PERCUSION);
                ps.setNull(10, Types.VARCHAR);
                ps.setNull(11, Types.INTEGER);
                ps.setNull(12, Types.VARCHAR);
                ps.setNull(13, Types.INTEGER);
                ps.setString(14, percusion.getTipoParche());
                ps.setInt(15, percusion.getDiametroCm());

            } else {
                throw new SQLException("Tipo de instrumento no soportado: " + instrumento.getClass());
            }
            ps.setString(15, instrumento.getCodigo());

            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException(
                        "No se encontró el instrumento con código " + instrumento.getCodigo());
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al actualizar instrumento", e);
        }
    }

    @Override
    public void eliminar(Instrumento instrumento) throws PersistenciaException {
        if (instrumento.getCodigo() == null || instrumento.getCodigo().isBlank()) {
            throw new PersistenciaException("El código del instrumento es obligatorio para eliminar.");
        }

        try (Connection conn = ConexionBDD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_ELIMINAR)) {

            ps.setString(1, instrumento.getCodigo());

            if (ps.executeUpdate() == 0) {
                throw new PersistenciaException(
                        "No se encontró el instrumento con código " + instrumento.getCodigo());
            }

        } catch (SQLException e) {
            throw new PersistenciaException("Error al eliminar instrumento", e);
        }
    }

    private Instrumento mapear(ResultSet rs) throws SQLException {
        String codigo = rs.getString("codigo");
        String nombre = rs.getString("nombre");
        String marca = rs.getString("marca");
        int anioFabricacion = rs.getInt("anio_fabricacion");
        int gradoDeterioro = rs.getInt("grado_deterioro");
        String fechaIngreso = rs.getString("fecha_ingreso");
        String estado = rs.getString("estado");
        String rutCliente = rs.getString("rut_cliente");
        String tipo = rs.getString("tipo_instrumento"); // CUERDA, VIENTO o PERCUSION

        Instrumento instrumento;

        switch (tipo) {
            case "CUERDA" -> {
                String encordado = rs.getString("encordado");
                int numCuerdas = rs.getInt("num_cuerdas");
                instrumento = new CuerdaAntigua(
                        codigo, nombre, marca, anioFabricacion,
                        gradoDeterioro, fechaIngreso, rutCliente,
                        encordado, numCuerdas
                );
            }
            case "VIENTO" -> {
                String sistLlave = rs.getString("sist_llave");
                int numLlave = rs.getInt("num_llave");
                instrumento = new VientoMadera(
                        codigo, nombre, marca, anioFabricacion,
                        gradoDeterioro, fechaIngreso, rutCliente,
                        sistLlave, numLlave
                );
            }
            case "PERCUSION" -> {
                String tipoParche = rs.getString("tipo_parche");
                int diametroCm = rs.getInt("diametro_cm");
                instrumento = new PercusionAntigua(
                        codigo, nombre, marca, anioFabricacion,
                        gradoDeterioro, fechaIngreso, rutCliente,
                        tipoParche, diametroCm
                );
            }
            default -> throw new SQLException("Tipo de instrumento desconocido: " + tipo);
        }

        return instrumento;
    }
}
