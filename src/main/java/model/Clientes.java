package model;

public class Clientes {
    private int id_clientes;
    private String nombre;
    private String telefono;
    private String direccion;

    public Clientes(int id_clientes, String nombre, String telefono, String direccion){
        this.id_clientes = id_clientes;
        this.nombre = nombre;
        this.telefono = telefono;
        this.direccion = direccion;
    }
    public Clientes(){

    }

    public void setId_clientes (int id_clientes){
        this.id_clientes = id_clientes;
    }
    public int getId_clientes(){
        return id_clientes;
    }
    public void setNombre (String nombre){
        this.nombre = nombre;
    }
    public String getNombre (){
        return nombre;
    }
    public void setTelefono (String telefono){
        this.telefono = telefono;
    }
    public String getTelefono(){
        return telefono;
    }
    public void setDireccion (String direccion){
        this.direccion = direccion;
    }
    public String getDireccion(){
        return direccion;
    }

}
