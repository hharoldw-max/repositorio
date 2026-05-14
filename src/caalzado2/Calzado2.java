package caalzado2;
import java.sql.*;
import java.sql.SQLException;

public class Calzado2{

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/sistema_ventas?useSSL=false";
        String user = "root";
        String password = "";
        
        
        try{
            
            Connection conn =DriverManager.getConnection(url, user, password);
            
            Statement Mensajero = conn.createStatement();
            
            //ExecuteQuery --> traer datos (select)
            //ExecuteUpdate --> modifcar /  datos (update , delete , create)

          //DELETE 
          /*
          int id_eliminar = 1;

            String queryEliminar = "Delete from sistema_ventas.usuarios where id_usuario=" + id_eliminar;

            int delete = Mensajero.executeUpdate(queryEliminar);

            if (delete > 0) {
                System.out.println("Se elimino correctamente");
            } else {
                System.out.println("El registro no existe");
            }
*/
            //UPDATE 
            /*
            int id_modificar = 2;
            String nombre = "Julian";
            String contrasena = "1234565";


          String queryModificar = "Update sistema_ventas.usuarios SET usuario='"+nombre+"',contraseña='"+contrasena+"' where id_usuario ="+id_modificar;
          
          int update = Mensajero.executeUpdate(queryModificar);
          
          if (update>0){
              System.out.println("Modifico Correctamente ");}else{
              System.out.println("El registro no se modifico");
          }
          */
          
         //CREATE 
         
         /*   String nombre = "Julianpruebas";
            String contrasena = "1234565";


          String querycrear = "insert into sistema_ventas.usuarios(usuario,contraseña) values ('"+nombre+"','"+contrasena+"');";
          
          int update = Mensajero.executeUpdate(querycrear);
          
          if (update>0){
              System.out.println("creo Correctamente ");}else{
              System.out.println("El registro no se pudo crear");
          }*/
          
         //READ
         
         String queryTraer = "select * from sistema_ventas.usuarios ";
                 
         ResultSet rs = Mensajero.executeQuery(queryTraer);
         
         while(rs.next()){
            
             System.out.println("El ID del usuario es :"+rs.getString("id_usuario"));
             
             System.out.println("El Nombre del usuario es :"+rs.getString("usuario"));
             
             System.out.println("La contraseña del usuario es :"+rs.getString("contraseña"));
             
             System.out.println("____________________________");

             
         }
            
            
            
        }catch(SQLException e){
            
            e.printStackTrace();
            
            
        }}

    
}
