/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.utxicotepec.Bibliotecadigital.model;

/**
 *
 * @author JUSTO SIERRA
 */
public class registroModel {

    public int getId_administrador() {
        return id_administrador;
    }

    public void setId_administrador(int id_administrador) {
        this.id_administrador = id_administrador;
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
        return Correo_Electronico;
    }

    public void setCorreo_Electronico(String Correo_Electronico) {
        this.Correo_Electronico = Correo_Electronico;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public String getFecha_registro() {
        return Fecha_registro;
    }

    public void setFecha_registro(String Fecha_registro) {
        this.Fecha_registro = Fecha_registro;
    }
    int id_administrador;
    String nombre;
    String primerApellido;
    String segundoApellido;
    String Correo_Electronico;
    String Password;
    String Fecha_registro;
    public registroModel () {
        
    }

public registroModel (int id_administrador, String nombre, String primerApellido, String segundoApellido, String Correo_electronico, String Password, String Fecha_registro) {
       
    this.id_administrador = id_administrador;
    this.nombre = nombre;
    this.primerApellido = primerApellido;
    this.segundoApellido = segundoApellido;
    this.Correo_Electronico = Correo_electronico;
    this.Password = Password;
    this.Fecha_registro = Fecha_registro;
            }
   
public registroModel ( String nombre, String primerApellido, String segundoApellido, String Correo_electronico, String Password, String Fecha_registro) {
       
    this.nombre = nombre;
    this.primerApellido = primerApellido;
    this.segundoApellido = segundoApellido;
    this.Correo_Electronico = Correo_electronico;
    this.Password = Password;
    this.Fecha_registro = Fecha_registro;
            }
}

