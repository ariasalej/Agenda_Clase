/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.*;
import java.util.ArrayList;

/**
 *
 * @author DELL
 */
public class Cconsultas {

    //de la librería sql usamos como atributo un objeto de tipo conexión, que es necesario para ejecutar las consultas
    Connection con;
    String query;

    //constructores
    public Cconsultas() {

    }

    //para ejecutar el método recibimos por parámetro una conexión activa
    public boolean ingresar(Connection con, String nombres, String apellidos, String telefono, String direccion, String email) {
        //añadi el traibuto de conexion
        this.con = con;
        query = "INSERT INTO datos(id,nombres,apellidos,telefono,direccion,email) VALUES (null,'" + nombres + "','" + apellidos + "','" + telefono + "','" + direccion + "','" + email + "');";
        try {
            //preparo la consulta
            PreparedStatement preparar = con.prepareStatement(query);
            //ejecuto la consulta luego de prepararla
            preparar.executeUpdate();
            return true;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return false;
        }
    }

    //para ejecutar el método recibimos por parámetro una conexión activa
    public ArrayList<Ccontacto> consultar(Connection con) {
        this.con = con;
        query = "SELECT * FROM datos";
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            //preparo la consulta
            PreparedStatement preparar = con.prepareStatement(query);
            //ejecuto la consulta luego de prepararla
            ResultSet resultado = preparar.executeQuery();
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;

        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }
    }

    public boolean delete(Connection con, String id) {
        //añadi el traibuto de conexion
        this.con = con;
        try {
            String query = "DELETE from datos WHERE datos.id like '%" + id + "%';"; //en sql llamamos la base para traer todos los campos
            PreparedStatement preparar2 = con.prepareStatement(query);
            preparar2.executeUpdate(); // Ejecuta el DELETE
            return true;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return false;
        }//try para el query
    }//punto 3

    public boolean update(Connection con, String id, String nombres, String apellidos, String telefono, String direccion, String email) {
        //añadi el traibuto de conexion
        this.con = con;
        try {
            String query2 = "UPDATE datos SET nombres = '" + nombres + "', apellidos = '" + apellidos + "', telefono = '" + telefono + "', direccion = '" + direccion + "', email = '" + email + "' WHERE id LIKE '" + id + "';"; //en sql llamamos la base para traer todos los campos
            PreparedStatement preparar2 = con.prepareStatement(query2);
            preparar2.executeUpdate(); // Ejecuta el DELETE
            return true;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return false;
        }//try para el query
    }//punto 4

    public ArrayList<Ccontacto> selectciudad(Connection con, String ciudad) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        if (ciudad == null) {
            System.out.println("selectciudad: la ciudad es null");
            return lista;
        }
        try {
            // Usamos LIKE para permitir coincidencias parciales y trim para quitar espacios
            String query = "SELECT * FROM datos WHERE direccion LIKE ? ORDER BY nombres;";
            PreparedStatement preparar = con.prepareStatement(query);
            preparar.setString(1, "%" + ciudad.trim() + "%");

            ResultSet resultado = preparar.executeQuery();
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),
                        resultado.getString("telefono"),
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            resultado.close();
            preparar.close();
            System.out.println("selectciudad: consulta ejecutada correctamente. encontrados=" + lista.size());
        } catch (SQLException ex) {
            System.out.println("selectciudad: Error en SQL: " + ex.getMessage());
            ex.printStackTrace();
        }
        return lista;
    }//fin punto 5

    public ArrayList<Ccontacto> selectrango(Connection con, int valor1, int valor2) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos WHERE id BETWEEN " + valor1 + " AND " + valor2 + ";";
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 6

    public ArrayList<Ccontacto> selectnombre(Connection con, String nombre) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos WHERE nombres LIKE '" + nombre + "%';"; //en sql llamamos la base para traer todos los campos
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 7

    public ArrayList<Ccontacto> selectapellido(Connection con, String apellido) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos WHERE apellidos LIKE '" + apellido + "%';"; //en sql llamamos la base para traer todos los campos
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 8

    public ArrayList<Ccontacto> selectid(Connection con, String id) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos WHERE id = '" + id + "';"; //en sql llamamos la base para traer todos los campos
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 9

    public ArrayList<Ccontacto> selectcalle(Connection con) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos WHERE direccion LIKE 'cl%';";
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 10

    public ArrayList<Ccontacto> selectcarrera(Connection con) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos WHERE direccion LIKE 'cr%';";
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 11

    public ArrayList<Ccontacto> selectprefijo(Connection con, String datolistar) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos WHERE telefono LIKE '" + datolistar + "%';";
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 12

    public ArrayList<Ccontacto> selectAlfab(Connection con) {
        //añadi el traibuto de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos ORDER BY nombres;";
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 13

    public ArrayList<Ccontacto> selectpar(Connection con) {
        //añadi el tributo de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos where datos.id%2=0;";
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 14

    public ArrayList<Ccontacto> selectimpar(Connection con) {
        //añadi el tributo de conexion
        this.con = con;
        ArrayList<Ccontacto> lista = new ArrayList<>();
        try {
            String query = "SELECT * FROM datos where datos.id%2!=0;";
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            while (resultado.next()) {
                Ccontacto c = new Ccontacto(
                        resultado.getInt("id"),
                        resultado.getString("nombres"),
                        resultado.getString("apellidos"),//me esta tomando los contactos de resultado
                        resultado.getString("telefono"),//y lo añade al arraylist
                        resultado.getString("direccion"),
                        resultado.getString("email")
                );
                lista.add(c);
            }
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 15

    public ArrayList<String> selectsolo(Connection con, String datolistar) {
        //añadi el tributo de conexion
        this.con = con;
        ArrayList<String> lista = new ArrayList<>();
        try {
            String query = "SELECT datos." + datolistar + " FROM datos;";
            PreparedStatement preparar = con.prepareStatement(query);//aca preparo la consulta(query)
            ResultSet resultado = preparar.executeQuery();//ejecuto la preparacion, que me trae todos los campos del sql(matriz)
            switch (datolistar) {
                case "id":
                    while (resultado.next()) {
                        String c = (Integer.toString(resultado.getInt("id")));
                        lista.add(c);
                    }
                case "nombres":
                    while (resultado.next()) {
                        String c = (resultado.getString("nombres"));
                        lista.add(c);
                    }
                case "apellidos":
                    while (resultado.next()) {
                        String c = (resultado.getString("apellidos"));
                        lista.add(c);
                    }
                case "direccion":
                    while (resultado.next()) {
                        String c = (resultado.getString("direccion"));
                        lista.add(c);
                    }
                case "telefono":
                    while (resultado.next()) {
                        String c = (resultado.getString("telefono"));
                        lista.add(c);
                    }
                case "email":
                    while (resultado.next()) {
                        String c = (resultado.getString("email"));
                        lista.add(c);
                    }
                default:
                    if (datolistar.isEmpty()) {
                        lista = null;
                    }//if para el default
            }//switch para ver que pusieron
            System.out.println("Consulta correcta");
            return lista;
        } catch (SQLException ex) {
            System.out.println("Error en el sql");
            return null;
        }//try para el query
    }//fin punto 16
}
