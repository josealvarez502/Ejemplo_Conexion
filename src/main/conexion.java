
package main;
// importa driver manager
//Permite establecer la conexion base de datos

import java.sql.DriverManager;

// Representa la conexion activa entre java y msql
import java.sql.Connection;

//Permite manejar errores relacionados conn la base de datos

import java.sql.SQLException;

//Declaracion de la clase conexion.
//Est6a clase se encarga de conectar Java com Mysql
public class conexion {
    //Variable que almacena el usuario de Mysql
    //Nuestro gestor tiene el usuario root
    private static String User = "root";
    //variable que almacxena la contraseña del usuario de mysql
    private static String Password  ="123456789";
    /*
    Variable que almacena la url de la conexion de la base de datos
    jdbc:mysql:// Indica que se usara mysql
    localhost indica que mysql esta en la misma computadora
    3306 Es el puerto por defecto de mysql
    ejemplo1 es el nombre de la base de datos
    */
    private static String Url = "jdbc:mysql://localhost:3306/ejemplo1";
    /*Metodo publico llamado getConnection
    Devuelve un objeto tipo connection
    Este metodo intenta conectarse a la base de datos 
    
    */
    
    public Connection getConnection(){
        
    //Se declara una variable llamada conx de tipo connection
    //Se indica con null porque todavia no existe uso de conexion
        Connection conx = null;
        try{
            /*
            DriverMAnager intenta estableceer la conexion mysql.
            //se envia:
            Url: direccion de la base de datos
            User: Usuario de mysql
            Passwor: Contraseña configura con Workbench
            */
        
            conx = (Connection)DriverManager.getConnection(Url, User, Password);
            //Si la conexion fue exito
            System.out.println("Conexion Establecida");
            //Bloque catch
            //Se ejecuta si ocurre un error al intentar conectarse a mysql
        }catch(SQLException e){
            System.out.println("Error en la conexion");
        }
        //Devuelve la conexion
        //Si la conexion fue exitosa, Devuelve el objeto conx
        //si hubo algun error,  devuelve null.
        return conx;
}
}