package caalzado2;

import java.sql.*;
import java.sql.SQLException;
import java.util.Scanner;

public class Calzado2 {

    public static void main(String[] args) {
        int id_modificar;
        String nombre;
        String contrasena;

        String url = "jdbc:mysql://localhost:3306/sistema_ventas?useSSL=false";
        String user = "root";
        String password = "";

        try {

            Scanner scanner = new Scanner(System.in);

   


            Connection conn = DriverManager.getConnection(url, user, password);
            

            Statement Mensajero = conn.createStatement();

             int opcion = 0;
           
            while (opcion != 6) {
                  
            
                        System.out.println("Que accion quiere realizar : ");
            System.out.println("Marque 1 para consultar la tabla");
            System.out.println("Marque 2 para consultar un registro especifico");
            System.out.println("Marque 3 para anadir un registro");
            System.out.println("Marque 4 para modificar un registro");
            System.out.println("Marque 5 para Eliminar un registro");
            System.out.println("Marque 6 para Salir");
            
            opcion = scanner.nextInt();
              

                switch (opcion) {
                    
                                
                    //ExecuteQuery --> traer datos (select)
                    //ExecuteUpdate --> modifcar /  datos (update , delete , create)
                    //DELETE 
                    case 5:

                        System.out.println("Digite el id del registro a Elminar");
                        int id_eliminar = scanner.nextInt();

                        String queryEliminar = "Delete from sistema_ventas.usuarios where id_usuario=" + id_eliminar;

                        int delete = Mensajero.executeUpdate(queryEliminar);

                        if (delete > 0) {
                            System.out.println("Se elimino correctamente");
                        } else {
                            System.out.println("El registro no existe");
                        }
                        break;
                    //UPDATE 
                    case 4:

                        System.out.println("Digite el id del registro a modificar");
                        id_modificar = scanner.nextInt();
                        scanner.nextLine();
                        System.out.println("Digite el nombre");
                        nombre = scanner.nextLine();
                        System.out.println("Digite la contrasena");
                        contrasena = scanner.nextLine();

                        String queryModificar = "Update sistema_ventas.usuarios SET usuario='" + nombre + "',contraseña='" + contrasena + "' where id_usuario =" + id_modificar;

                        int update = Mensajero.executeUpdate(queryModificar);

                        if (update > 0) {
                            System.out.println("Modifico Correctamente ");
                        } else {
                            System.out.println("El registro no se modifico");
                        }

                        break;
                    //CREATE 
                    case 3:
                        //limpiar buffer
                        scanner.nextLine();
                        System.out.println("Digite el nombre");
                        nombre = scanner.nextLine();

                        System.out.println("Digite la contrasena");
                        contrasena = scanner.nextLine();

                        String querycrear = "insert into sistema_ventas.usuarios(usuario,contraseña) values ('" + nombre + "','" + contrasena + "');";

                        update = Mensajero.executeUpdate(querycrear);

                        if (update > 0) {
                            System.out.println("creo Correctamente ");
                        } else {
                            System.out.println("El registro no se pudo crear");
                        }
                        break;

                    //READ
                    case 1:
                        String queryTraer = "select * from sistema_ventas.usuarios ";

                        ResultSet rs = Mensajero.executeQuery(queryTraer);

                        while (rs.next()) {

                            System.out.println("El ID del usuario es :" + rs.getString("id_usuario"));

                            System.out.println("El Nombre del usuario es :" + rs.getString("usuario"));

                            System.out.println("La contraseña del usuario es :" + rs.getString("contraseña"));

                            System.out.println("____________________________");

                        }

                        //READ ONE
                        break;

                    case 2:

                        System.out.println("Digite el id del registro a consultar");
                        int id_usuario = scanner.nextInt();
                        String queryTraerUno = "select * from sistema_ventas.usuarios where id_usuario=" + id_usuario;

                        ResultSet TraerUno = Mensajero.executeQuery(queryTraerUno);

                        while (TraerUno.next()) {

                            System.out.println("El ID del usuario es :" + TraerUno.getString("id_usuario"));

                            System.out.println("El Nombre del usuario es :" + TraerUno.getString("usuario"));

                            System.out.println("La contraseña del usuario es :" + TraerUno.getString("contraseña"));

                            System.out.println("____________________________");

                        }
                        break;
                        
                    case 6:
                        System.out.println("Adios");
                        break;
                        
                      

                }
                opcion = 0;
            } 

        } catch (SQLException e) {

            e.printStackTrace();

        }
    }

}
