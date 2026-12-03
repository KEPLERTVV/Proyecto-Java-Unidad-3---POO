/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.data;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author Medel
 */
public class Conexion {
    
    private static final String URL = System.getenv().getOrDefault(
            "APP_DB_URL", "jdbc:mysql://localhost:3306/appempresa");
    private static final String USER = System.getenv().getOrDefault("APP_DB_USER", "root");
    private static final String PASSWORD = System.getenv().getOrDefault("APP_DB_PASSWORD", "");
    Connection conn = null;
    
    
    public Connection conectar() { // en este metodo se establece la conexion a la base de datos
        try {
            conn = DriverManager.getConnection(URL, USER, PASSWORD); // Establecer la conexión
            System.out.println("Conexion establecida"); // 
            
        }catch(SQLException e){
            System.out.println("Error al conectar a la base de datos: " + e.getMessage());
        }
 return conn;
    }
    
    public void cerrarConexion(){ //se cierra xdddd
    try{
        if(conn != null){ // Verificar si la conexión no es nula
            conn.close();
            System.out.println("Conexión cerrada");
        }
    }catch(SQLException e){
        System.out.println("Excepción: " + e.getMessage()); 
    }
}//fin del metodo
    
    
    
}
