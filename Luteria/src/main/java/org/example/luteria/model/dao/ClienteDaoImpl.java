package org.example.luteria.model.dao;

import org.example.luteria.model.conexion.ConexionBDD;
import org.example.luteria.model.model.Cliente;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDaoImpl implements ClienteDao{
    @Override
    public List<Cliente> obtenerTodos() throws PersistenciaException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente ORDER BY nom_cli";

        try(Connection con = ConexionBDD.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                lista.add(mapper(rs));
            }
        } catch (SQLException e) {
            throw new PersistenciaException("Error: No se pudo acceder a la base de datos" + e.getMessage());
        }
        return lista;
    }

    @Override
    public void insertar(Cliente cliente) throws PersistenciaException {
        String sql = "INSERT INTO cliente (rut_cli, nom_cli, tel_cli, correo_cli, dir_cli)" + "VALUES (?, ?, ?, ?, ?)";
        try(Connection con = ConexionBDD.getConnection();
        PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
            if(cliente instanceof Cliente cl){
                ps.setString(1, cl.getRut());
                ps.setString(2, cl.getNombre());
                ps.setString(3, cl.getTelefono());
                ps.setString(4, cl.getCorreo());
                ps.setString(5, cl.getDireccion());
            }
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException("Error: No fue posible insertar los datos del nuevo cliente: " + e.getMessage());
        }
    }

    @Override
    public void actualizar(Cliente cliente) throws PersistenciaException {
        String sql = "UPDATE cliente SET rut_cli = ?, nom_cli = ?, tel_cli = ?, correo_cli = ?, dir_cli = ?" + "WHERE rut_cli = ?";

        try(Connection con = ConexionBDD.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, cliente.getRut());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());
            ps.setString(5, cliente.getDireccion());
            ps.setString(6, cliente.getRut());
            ps.executeUpdate();
        }catch (SQLException e){
            throw new PersistenciaException("Error: No fue posible actualizar la BDD de cliente: " + e.getMessage());
        }

    }

    @Override
    public void eliminar(Cliente cliente) throws PersistenciaException {
        String sql = "DELETE FROM cliente WHERE rut_cli = ?";
        try(Connection con = ConexionBDD.getConnection();
        PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1, cliente.getRut());
            int filas = ps.executeUpdate();
            if (filas == 0){
                throw new PersistenciaException("Error: No hay nada que eliminar");
            }
        }catch (SQLException e){
            throw new PersistenciaException("Error: No se pudo ejecutar la query de eliminacion: " + e.getMessage());
        }

    }

    private Cliente mapper(ResultSet rs) throws SQLException{
        String rut = rs.getString("rut_cli");
        String nombre = rs.getString("nom_cli");
        String telefono = rs.getString("tel_cli");
        String correo = rs.getString("correo_cli");
        String direccion = rs.getString("dir_cli");

        Cliente cliente = new Cliente(
                rut, nombre, telefono, correo, direccion
        );
        return cliente;
    }
}
