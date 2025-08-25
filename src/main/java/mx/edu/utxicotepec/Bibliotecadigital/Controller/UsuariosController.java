/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mx.edu.utxicotepec.Bibliotecadigital.Controller;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import mx.edu.utxicotepec.Bibliotecadigital.conexion.ConexionDB;
import mx.edu.utxicotepec.Bibliotecadigital.model.UsuariosModel;


/**
 *
 * @author JUSTO SIERRA
 */
/**
 *
 * @author USUARIO
 */
public class UsuariosController {
           public static boolean insertarusuario(UsuariosModel usuario){ 
       String sql = "INSERT INTO usuario (Nombre,primerApellido,segundoApellido,Correo_Electronico,contraseña,Fecha_Registro) VALUES(?,?,?,?,?,?)";
       try(Connection con = ConexionDB.ObtenerConexion();
           PreparedStatement ps = con.prepareStatement(sql)){
           
           ps.setString(1,usuario.getNombre());
            ps.setString(2,usuario.getPrimerapellido());
             ps.setString(3,usuario.getSegundoapellido());
              ps.setString(4,usuario.getCorreo());
            ps.setString(5,usuario.getPassword()); 
            ps.setString(6,usuario.getFechadenacimiento());
       ps.executeUpdate();
       return true;
       }catch(SQLException ex){
           ex.printStackTrace();
           return false;
       }
               }
           public static List<UsuariosModel>obtenerTodos(){
    var lista = new ArrayList<UsuariosModel>();
    String sql = "SELECT * FROM usuario";
    try(Connection con = ConexionDB.ObtenerConexion();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql)){
        while(rs.next()){
        lista.add(new UsuariosModel(rs.getInt("ID_Usuario"),rs.getString("Nombre"),rs.getString("primerApellido"),rs.getString("segundoApellido"),rs.getString("Correo_Electronico"),rs.getString("contraseña"),rs.getString("Fecha_Registro")));

        }
        }catch(SQLException ex){
        ex.printStackTrace();
    }
    return lista;
}

           public static boolean eliminarusuario(int idUsuario){
               String sql ="DELETE FROM usuario WHERE  ID_Usuario = ?";
               try(Connection con = ConexionDB.ObtenerConexion();PreparedStatement ps = con.prepareStatement(sql)){         
                   ps.setInt(1,idUsuario);
                   ps.executeUpdate();
                  return true;
                   
               }catch(SQLException ex){
                   ex.printStackTrace();
                   return false;
               }
}

     public static List<UsuariosModel> buscarUsuarioPorNombre(String nombrebusqueda){
        List<UsuariosModel> listaUsuarios = new ArrayList<>();
                String sql = "SELECT * FROM usuario WHERE Nombre LIKE ?";
        try(Connection con = ConexionDB.ObtenerConexion();PreparedStatement ps = con.prepareStatement(sql)){
            ps.setString(1,"%"+nombrebusqueda+"%" ); 
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                UsuariosModel usuario = new UsuariosModel();
                usuario.setIdUsuario(rs.getInt("ID_Usuario"));
                usuario.setNombre(rs.getString("Nombre"));
                usuario.setPrimerapellido(rs.getString("primerApellido"));
                usuario.setSegundoapellido(rs.getString("segundoApellido"));
                usuario.setCorreo(rs.getString("Correo_Electronico"));
                usuario.setPassword(rs.getString("contraseña"));
                usuario.setFechadenacimiento(rs.getString("Fecha_Registro"));
                
             listaUsuarios.add(usuario);
            }
        }catch(SQLException ex){
            ex.printStackTrace();
        }
        return listaUsuarios;
    } 

           public boolean Login(String usuario,String password){
               String sql ="SELECT * FROM usuario WHERE usuario = ? AND password = ?";
               try(Connection conn = ConexionDB.ObtenerConexion();
                       PreparedStatement ps = conn.prepareStatement(sql)){
                   ps.setString(1,usuario);
                   ps.setString(2,password);
                   
                   try(ResultSet rs = ps.executeQuery()){
                       return rs.next();
                   }
               }catch(SQLException ex){
                   ex.printStackTrace();
                   return false;
               }
           }
                   public static boolean actualizarusuarios(UsuariosModel usuario){ 
       String sql = "UPDATE usuario SET  Nombre=?,primerApellido=?,segundoApellido=?,Correo_Electronico=?,contraseña=?,Fecha_Registro=? where ID_Usuario=?";
       boolean actualizado = false;
       try(Connection con = ConexionDB.ObtenerConexion();PreparedStatement ps = con.prepareStatement(sql)){    
           ps.setString(1,usuario.getNombre());
            ps.setString(2,usuario.getPrimerapellido());
             ps.setString(3,usuario.getSegundoapellido());
            ps.setString(4,usuario.getCorreo());
           ps.setString(5,usuario.getPassword());
           ps.setString(6,usuario.getFechadenacimiento());
           ps.setInt(7,usuario.getIdUsuario());
           
       int filasafectadas = ps.executeUpdate();
       actualizado = filasafectadas>0;
       
       }catch(SQLException ex){
           ex.printStackTrace();
           
       }
       return actualizado;
                   }

}

