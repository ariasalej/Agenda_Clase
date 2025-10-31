/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

//descargar librerías de https://www.mysql.com/products/connector/
import java.sql.Connection;
import java.sql.DriverManager;

/**
 *
 * @author DELL
 */
public class Cconexion {

    //String usuario = "root";
    //String contrasena = "";
    //String url = "jdbc:mysql://localhost:3306/agenda";
    String usuario = "programacion";
    String contrasena = "#3Programacion3";
    String url = "jdbc:mysql://72.167.84.254/agenda";

    public Connection conectar() {
        Connection con = null;
        try {
            con = DriverManager.getConnection(url, usuario, contrasena);
            System.out.println("conexion correcta");
            return con;
        } catch (Exception e) {
            return null;
        }
    }

    public void desconectar(Connection con) {
        try {
            con.close();
            System.out.println("se cerro la conexion");
        } catch (Exception e) {
            System.out.println(e.toString());
        }

    }

}
