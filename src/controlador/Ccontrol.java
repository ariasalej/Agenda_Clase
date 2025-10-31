/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.Connection;
import java.sql.ResultSet;
import java.util.ArrayList;
import modelo.*;

/**
 *
 * @author DELL
 */
public class Ccontrol {

    Cconexion con = new Cconexion();//entro al constructor vacio (neatbeans lo asume) de conexion
    Connection conecta;
    Cconsultas consulta = new Cconsultas();//entro al constructor de consultas

    public Ccontrol() {

    }

    public boolean insertar(String nombres, String apellidos, String direccion, String telefono, String email) {
        conecta = con.conectar();
        boolean bandera = true;
        if (conecta != null) { //aca hay una validacion de la conexion 1
            bandera = consulta.ingresar(conecta, nombres, apellidos, direccion, telefono, email);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return bandera;
    }

    public ArrayList<Ccontacto> consultar() {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.consultar(conecta);
            con.desconectar(conecta);
            return lista;
        } else {
            return null;
        }
    }

    public ArrayList<Ccontacto> borrar(String id) {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        boolean bandera = true;
        if (conecta != null) { //aca hay una validacion de la conexion 1
            bandera = consulta.delete(conecta, id);
            con.desconectar(conecta);
            lista = consultar();
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }  //punto 3

    public ArrayList<Ccontacto> editar(String id, String nombres, String apellidos, String telefono, String direccion, String email) {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        boolean bandera = true;
        if (conecta != null) { //aca hay una validacion de la conexion 1
            bandera = consulta.update(conecta, id, nombres, apellidos, telefono, direccion, email);
            con.desconectar(conecta);
            System.out.println("datos editados bd");
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        lista = consultar();
        return lista;
    }//fin 4

    public ArrayList<Ccontacto> listarCiudad(String ciudad) {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        System.out.println("listarCiudad: conecta=" + conecta + " ciudad='" + ciudad + "'");
        if (conecta != null) {
            try {
                lista = consulta.selectciudad(conecta, ciudad);
            } catch (Exception e) {
                System.out.println("listarCiudad: Excepción al llamar selectciudad: " + e.getMessage());
                e.printStackTrace();
            } finally {
                con.desconectar(conecta);
            }
        } else {
            System.out.println("listarCiudad: no se pudo conectar con la BD");
        }
        System.out.println("listarCiudad: lista.size()=" + (lista == null ? "null" : lista.size()));
        return lista;
    }//fin 5

    public ArrayList<Ccontacto> listarrango(String x) {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            String texto = x.trim();
            if (texto.contains(",")) { // verifica que tenga una coma
                String[] partes = texto.split(",");
                if (partes.length == 2) {
                    int valor1 = Integer.parseInt(partes[0].trim());
                    int valor2 = Integer.parseInt(partes[1].trim());
                    lista = consulta.selectrango(conecta, valor1, valor2);
                    con.desconectar(conecta);
                }
            } else {
                return null;
            }//if para verificar sean ids
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 6

    public ArrayList<Ccontacto> buscarnombre(String x) {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectnombre(conecta, x);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 7

    public ArrayList<Ccontacto> buscarapellido(String x) {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectapellido(conecta, x);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 8

    public ArrayList<Ccontacto> buscarid(String x) {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectid(conecta, x);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 9

    public ArrayList<Ccontacto> listarcalles() {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectcalle(conecta);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin punto 10

    public ArrayList<Ccontacto> listarcarrera() {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectcarrera(conecta);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin punto 11

    public ArrayList<Ccontacto> listarPrefijo(String x) {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectprefijo(conecta, x);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 12

    public ArrayList<Ccontacto> listarAlfabeto() {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectAlfab(conecta);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 13

    public ArrayList<Ccontacto> listarpar() {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectpar(conecta);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 14

    public ArrayList<Ccontacto> listarimpar() {
        ArrayList<Ccontacto> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectimpar(conecta);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 15

    public ArrayList<String> listarsolo(String datolistar) {
        ArrayList<String> lista = new ArrayList<>();
        conecta = con.conectar();
        if (conecta != null) { //aca hay una validacion de la conexion 1
            lista = consulta.selectsolo(conecta, datolistar);
            con.desconectar(conecta);
        } else {
            System.out.println("no se pudo conectar con la BD");
        }//fin if else para validar la conexion
        return lista;
    }//fin 16
}
