/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.utxicotepec.Bibliotecadigital.model;

/**
 *
 * @author JUSTO SIERRA
 */
public class UsuariosModel {

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerapellido() {
        return primerapellido;
    }

    public void setPrimerapellido(String primerapellido) {
        this.primerapellido = primerapellido;
    }

    public String getSegundoapellido() {
        return segundoapellido;
    }

    public void setSegundoapellido(String segundoapellido) {
        this.segundoapellido = segundoapellido;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String Password) {
        this.Password = Password;
    }

    public String getFechadenacimiento() {
        return fechadenacimiento;
    }

    public void setFechadenacimiento(String fechadenacimiento) {
        this.fechadenacimiento = fechadenacimiento;
    }
         private int idUsuario;
    private  String nombre;
    private String primerapellido;
    private  String segundoapellido;
    private String correo;
    private String Password;
    private  String fechadenacimiento;
        public UsuariosModel(int idUsuario,String nombre,String primerapellido,String segundoapellido,String correo,String password,String fechadenacimiento){
    
    this.idUsuario = idUsuario;
    this.nombre = nombre;
    this.primerapellido = primerapellido;
    this.segundoapellido = segundoapellido;
    this.correo = correo;
    this.Password = password;
    this.fechadenacimiento = fechadenacimiento;
    }
    public UsuariosModel (String nombre,String primerapellido,String segundoapellido,String correo,String password,String fechadenacimiento){
            this.nombre = nombre;
    this.primerapellido = primerapellido;
    this.segundoapellido = segundoapellido;
    this.correo = correo;
    this.Password = password;
    this.fechadenacimiento = fechadenacimiento;
    }
    public UsuariosModel(){
    
}

    public String toString(){
        return this.nombre;
    }
}

