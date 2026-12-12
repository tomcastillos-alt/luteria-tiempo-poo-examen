package org.example.luteria.model.dao;

import org.example.luteria.model.conexion.ConexionBDD;
import org.example.luteria.model.model.CuerdaAntigua;
import org.example.luteria.model.model.Instrumento;
import org.example.luteria.model.model.PercusionAntigua;
import org.example.luteria.model.model.VientoMadera;
import org.example.luteria.model.utils.Validaciones;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JdbcInstrumentoDao implements InstrumentoDao{

    private static final int TIPO_CUERDA = 1;
    private static final int TIPO_VIENTO = 2;
    private static final int TIPO_PERCUSION = 3;

    private static final String SQL_LISTAR = "SELECT * FROM INSTRUMENTO ORDER BY fec_ingreso_ins";

    private static final String SQL_INSERTAR =
            "INSERT INTO INSTRUMENTO (CLIENTE_rut_cli, cod_ins, nom_ins, marca_ins, anio_fab_ins, " +
                    "deterioro_ins, estado_ins, tipo_ins, fec_ingreso_ins, encordado_cuerda_ins, num_cuerdas_ins, " +
                    "tipo_parche_ins, diam_perc_ins, siste_llave_ins, num_llave_ins) " +
                    "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

    private static final String SQL_ACTUALIZAR =
            "UPDATE INSTRUMENTO SET nom_ins = ?, marca_ins = ?, anio_fab_ins = ?, " +
                    "deterioro_ins = ?, fec_ingreso_ins = ?, estado_ins = ?, CLIENTE_rut_cli = ?, tipo_ins = ?, " +
                    "encordado_cuerda_ins = ?, num_cuerdas_ins = ?, siste_llave_ins = ?, num_llave_ins = ?, " +
                    "tipo_parche_ins = ?, diam_perc_ins = ? WHERE cod_ins = ?";

    private static final String SQL_ELIMINAR = "DELETE FROM INSTRUMENTO WHERE cod_ins = ?";

    @Override
    public List<Instrumento> obtenerTodos() throws PersistenciaException {
        List<Instrumento> instrumentos = new ArrayList<>();
        try(Connection conn = ConexionBDD.getConnection(); PreparedStatement ps = conn.prepareStatement(SQL_LISTAR);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()){
                instrumentos.add(mapear(rs));
            }

        }catch (SQLException e){
            throw new PersistenciaException("No se pudieron listar las carreteras: " + e.getMessage(), e);
        }
        return instrumentos;
    }

    @Override
    public void insertar(Instrumento instrumento) throws PersistenciaException {
        try (Connection conn = ConexionBDD.getConnection();
             PreparedStatement ps = conn.prepareStatement(SQL_INSERTAR)) {

            ps.setString(1, instrumento.getRutCliente());
            ps.setString(2, instrumento.getCodigo());
            ps.setString(3, instrumento.getNombre());
            ps.setString(4, instrumento.getMarca());
            ps.setInt(5, instrumento.getAnioFabricacion());
            ps.setInt(6, instrumento.getGradoDeterioro());
            ps.setString(7, instrumento.getEstado());
            ps.setDate(9, java.sql.Date.valueOf(
                    java.time.LocalDate.parse(instrumento.getFechaIngreso(), Validaciones.SALIDA)));

            if (instrumento instanceof CuerdaAntigua cuerda) {
                ps.setInt(8, TIPO_CUERDA);
                ps.setString(10, cuerda.getEncordado());
                ps.setInt(11, cuerda.getNumCuerdas());
                ps.setNull(12, Types.TINYINT);
                ps.setNull(13, Types.TINYINT);
                ps.setNull(14, Types.TINYINT);
                ps.setNull(15, Types.TINYINT);
            } else if (instrumento instanceof VientoMadera viento) {
                ps.setInt(8, TIPO_VIENTO);
                ps.setNull(10, Types.TINYINT);
                ps.setNull(11, Types.TINYINT);
                ps.setNull(12, Types.TINYINT);
                ps.setNull(13, Types.TINYINT);
                ps.setString(14, viento.getSisteLlave());
                ps.setInt(15, viento.getNumLlave());
            } else if (instrumento instanceof PercusionAntigua percusion) {
                ps.setInt(8, TIPO_PERCUSION);
                ps.setNull(10, Types.TINYINT);
                ps.setNull(11, Types.TINYINT);
                ps.setString(12, percusion.getTipoParche());
                ps.setInt(13, percusion.getDiametroCm());
                ps.setNull(14, Types.TINYINT);
                ps.setNull(15, Types.TINYINT);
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
            ps.setDate(5, java.sql.Date.valueOf(
                    java.time.LocalDate.parse(instrumento.getFechaIngreso(), Validaciones.SALIDA)));
            ps.setString(6, instrumento.getEstado());
            ps.setString(7, instrumento.getRutCliente());

            if (instrumento instanceof CuerdaAntigua cuerda) {
                ps.setInt(8, TIPO_CUERDA);
                ps.setString(9, cuerda.getEncordado());
                ps.setInt(10, cuerda.getNumCuerdas());
                ps.setNull(11, Types.TINYINT);
                ps.setNull(12, Types.TINYINT);
                ps.setNull(13, Types.TINYINT);
                ps.setNull(14, Types.TINYINT);
            } else if (instrumento instanceof VientoMadera viento) {
                ps.setInt(8, TIPO_VIENTO);
                ps.setNull(9, Types.TINYINT);
                ps.setNull(10, Types.TINYINT);
                ps.setString(11, viento.getSisteLlave());
                ps.setInt(12, viento.getNumLlave());
                ps.setNull(13, Types.TINYINT);
                ps.setNull(14, Types.TINYINT);
            } else if (instrumento instanceof PercusionAntigua percusion) {
                ps.setInt(8, TIPO_PERCUSION);
                ps.setNull(9, Types.TINYINT);
                ps.setNull(10, Types.TINYINT);
                ps.setNull(11, Types.TINYINT);
                ps.setNull(12, Types.TINYINT);
                ps.setString(13, percusion.getTipoParche());
                ps.setInt(14, percusion.getDiametroCm());
            } else {
                throw new SQLException("Tipo de instrumento no soportado: " + instrumento.getClass());
            }
            ps.setString(15, instrumento.getCodigo());

            ps.executeUpdate();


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
        String codigo = rs.getString("cod_ins");
        String nombre = rs.getString("nom_ins");
        String marca = rs.getString("marca_ins");
        int anioFabricacion = rs.getInt("anio_fab_ins");
        int gradoDeterioro = rs.getInt("deterioro_ins");
        String fechaIngreso = rs.getDate("fec_ingreso_ins").toLocalDate().format(Validaciones.SALIDA);
        String estado = rs.getString("estado_ins");
        String rutCliente = rs.getString("CLIENTE_rut_cli");
        int tipo = rs.getInt("tipo_ins"); 

        Instrumento instrumento;

        switch (tipo) {
            case TIPO_CUERDA -> {
                String encordado = rs.getString("encordado_cuerda_ins");
                int numCuerdas = rs.getInt("num_cuerdas_ins");
                instrumento = new CuerdaAntigua(
                        codigo, nombre, marca, anioFabricacion,
                        gradoDeterioro, fechaIngreso, rutCliente,
                        encordado, numCuerdas
                );
            }
            case TIPO_VIENTO -> {
                String sistLlave = rs.getString("siste_llave_ins");
                int numLlave = rs.getInt("num_llave_ins");
                instrumento = new VientoMadera(
                        codigo, nombre, marca, anioFabricacion,
                        gradoDeterioro, fechaIngreso, rutCliente,
                        sistLlave, numLlave
                );
            }
            case TIPO_PERCUSION -> {
                String tipoParche = rs.getString("tipo_parche_ins");
                int diametroCm = rs.getInt("diam_perc_ins");
                instrumento = new PercusionAntigua(
                        codigo, nombre, marca, anioFabricacion,
                        gradoDeterioro, fechaIngreso, rutCliente,
                        tipoParche, diametroCm
                );
            }
            default -> throw new SQLException("Tipo de instrumento desconocido: " + tipo);
        }

        instrumento.cargarEstado(estado);
        return instrumento;
    }
}
