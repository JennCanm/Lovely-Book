/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.utxicotepec.Bibliotecadigital.model;

/**
 *
 * @author JUSTO SIERRA
 */
public class crearModel {
     public int getId_creacion() {
        return id_creacion;
    }

    public void setId_creacion(int id_creacion) {
        this.id_creacion = id_creacion;
    }

    public String getCreador() {
        return creador;
    }

    public void setCreador(String creador) {
        this.creador = creador;
    }

    public String getFecha_creacion() {
        return fecha_creacion;
    }

    public void setFecha_creacion(String fecha_creacion) {
        this.fecha_creacion = fecha_creacion;
    }

    public int getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(int id_usuario) {
        this.id_usuario = id_usuario;
    }

    public int getId_libro() {
        return id_libro;
    }

    public void setId_libro(int id_libro) {
        this.id_libro = id_libro;
    }
    int id_creacion;
    String creador;
    String fecha_creacion;
    int id_usuario;
    int id_libro;
    public crearModel (){
        
    }
    public crearModel (int id_creacion, String creador, String fecha_creacion, int id_usuario, int id_libro){
        
    }
    public crearModel (String creador, String fecha_creacion, int id_usuario, int id_libro){
        
    }
    
}
