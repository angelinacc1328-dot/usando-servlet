package controller;

import connection.Conexion;
import model.Clientes;

import javax.swing.*;
import java.sql.*;
import java.util.ArrayList;

public class ClientesController {
    private Conexion conexion = new Conexion();//se crea el objeto que permite la conexion a la bd

    public boolean agregar (Clientes clientes) {
        Connection con = conexion.getConexion();//llamamos este metodo para que a la hora de agregar se conecte a la bd
        String query = "INSERT INTO clientes (nombre, telefono, direccion) VALUES(?,?,?)";
        try {
            PreparedStatement pst = con.prepareStatement(query); //el try ejecuta la query y se le asignan los valores a values
            pst.setString(1, clientes.getNombre());
            pst.setString(2, clientes.getTelefono());
            pst.setString(3, clientes.getDireccion());

            int resultado = pst.executeUpdate();

            if (resultado > 0) {
                JOptionPane.showMessageDialog(null, "cliente agregado correctamente");
            } else {
                JOptionPane.showMessageDialog(null, "error al agregar cliente");
            }
        }
        catch (Exception e) {
            e.printStackTrace();
        }
    }
    public boolean eliminar(int id){
        Connection con = conexion.getConexion();
        String query = "DELETE FROM clientes WHERE id_cliente = ?";
        try{
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt(1,id);
            int resultado = pst.executeUpdate();
            if (resultado>0){
                JOptionPane.showMessageDialog(null,"cliente eliminado correctamente");
            }
            else{
                JOptionPane.showMessageDialog(null, "error al eliminar cliente");
            }
        }
        catch (Exception e){
            e.printStackTrace();
        }
    }
    public boolean editar(Clientes clientes){
        Connection con = conexion.getConexion();
        String query = "UPDATE clientes SET nombre= ?,telefono =?,direccion =? WHERE id_cliente =?";
        try{
            PreparedStatement pst = con.prepareStatement(query);
            pst.setString(1, clientes.getNombre());
            pst.setString(2,clientes.getTelefono());
            pst.setString(3,clientes.getDireccion());
            pst.setInt(4,clientes.getId_clientes());
            int resultado = pst.executeUpdate();
            if (resultado >0){
                JOptionPane.showMessageDialog(null,"cliente actualizado correctamente");
            }
            else{
                JOptionPane.showMessageDialog(null,"error al actualizar cliente");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public ArrayList<Clientes> mostrar(){
        ArrayList<Clientes> listaClientes = new ArrayList<>();
        Connection con = conexion.getConexion();
        String query = "SELECT * FROM clientes";

        System.out.println("iniciando consulta de clientes");

        try{
            Connection con = conexion.getConexion();
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();//guarda resultado

            System.out.println("coneccion realizada con exito");

            while (rs.next()) {//de la bd sale a java
                Clientes clientes = new Clientes();

                clientes.setId_clientes(rs.getInt("id_cliente"));
                clientes.setNombre(rs.getString("nombre"));
                clientes.setTelefono(rs.getString("telefono"));
                clientes.setDireccion(rs.getString("direccion"));

                listaClientes.add(clientes);
                System.out.println("cliente encontrado:" + clientes.getNombre());

            }
            System.out.println("cantidad de clientes encontrados:"+ listaClientes.size());
        }
        catch (SQLException e) {
            System.out.println("error al encontrar cliente"+ e.getMessage());
            e.printStackTrace();
        }
        return listaClientes;

    }
}
