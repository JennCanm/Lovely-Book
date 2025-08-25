/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.utxicotepec.Bibliotecadigital.model;

/**
 *
 * @author JUSTO SIERRA
 */
public class administradorModel {
    public int getId_Administrador() {
        return id_Administrador;
    }

    public void setId_Administrador(int id_Administrador) {
        this.id_Administrador = id_Administrador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getCorreo_Electronico() {
        return correo_Electronico;
    }

    public void setCorreo_Electronico(String correo_Electronico) {
        this.correo_Electronico = correo_Electronico;
    }

    public String getFecha_registro() {
        return fecha_registro;
    }

    public void setFecha_registro(String fecha_registro) {
        this.fecha_registro = fecha_registro;
    }
    int id_Administrador;
    String nombre;
    String primerApellido;
    String segundoApellido;
    String correo_Electronico;
    String fecha_registro;
    public administradorModel (){
        
    }
     public administradorModel (int id_Administrador, String nombre, String primerApellido, String segundoApellido, String correo_Electronico, String fecha_registro){
        
    }
       public administradorModel ( String nombre, String primerApellido, String segundoApellido, String correo_Electronico, String fecha_registro){
        
    }
    
}
   