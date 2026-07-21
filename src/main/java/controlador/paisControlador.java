
package controlador;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import com.mycompany.practicaarquitectura.modelo.Pais;

public class paisControlador {
    //INSTANCIAR LA CONEXIÓN A LA BASE DE DATOS
    ConexionBDD conectar = new ConexionBDD();
    //CLASE QUE ME PERMITA CONECTARME DIRECTAMENTE A MYSQL
    Connection conectado = (Connection) conectar.conectar();
    //CLASE QUE ME PERMITE EJECUTAR MI SENTENCIA SQL
    PreparedStatement ejecutar;
    //OBTENER RESULTADOS DE LA CONSULTA
    ResultSet resultado;

    //MÉTODOS DE TRANSACCIONABILIDAD
    public void insertarPais(Pais p) {
        //1.- UTILIZAR EXCEPCIÓN
        try {//LANZAR TESTEAR UN CONJUNTO DE CÓDIGO 
            String sentenciaSQL = "INSERT INTO pais(nombre,capital)values "
                    + "('" + p.getNombre() + "','" + p.getCapital() + "');";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            //TODA INSERCIÓN DEVUELVE UN ESTADO >0 CUANDO FUE FAVORABLE Y MENOR A O CUANDO NO SE REALIZÓ 
            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null, 
                        "País Creado con éxito");
                ejecutar.close();
            } else {
                JOptionPane.showMessageDialog(null,         
                        "El País no ha sido creado,"
                        + " revise que los datos ingresados sean correctos");
            }
            conectado.close();

        } catch (SQLException e) {
            //CAPTURAR PARA DARLE UN TRATAMIENTO 
            JOptionPane.showMessageDialog(null, "Comuniquese con el Administrador para solicitar ayuda");
            System.out.println("---------------" + e);
        }
        
    }
    
  public ArrayList<String[]> obtenerPaises() {
        ArrayList<String[]> lregistros = new ArrayList<>();
        try {
            String sentenciaSQL = "select idPais, Nombre, Capital, estado FROM pais WHERE estado = 'activo'";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();
            
            
            while (res.next()) {
                String[] listaPaises = new String[4];
                listaPaises[0] = res.getInt("idPais") + "";
                listaPaises[1] = res.getString("Nombre");
                listaPaises[2] = res.getString("Capital");
                listaPaises[3] = res.getString("estado");
                lregistros.add(listaPaises);
            }
             ejecutar.close();
            conectado.close();
            return lregistros;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
            return lregistros;
    }
  
//public void imprimirPaises() {
//    
//        for (String[] pais : obtenerPaises()) {
//        //System.out.println(" " + pais[0]+pais[1]);        
//        }
//    }

  public void actualizarPais() {
    try {
        ArrayList<String[]> registros = new ArrayList<>();
        ejecutar = conectado.prepareCall("SELECT * FROM pais");
        ResultSet res = ejecutar.executeQuery();
        while (res.next()) {
            String[] Apais = new String[3];
            Apais[0] = res.getInt("idPais") + "";
            Apais[1] = res.getString("Nombre");
            Apais[2] = res.getString("Capital");
            registros.add(Apais);
        }
        
        Object[] opciones = new Object[registros.size()];
        for (int i = 0; i < registros.size(); i++) {
            opciones[i] = registros.get(i)[0] + " - " + registros.get(i)[1];
        }

        String seleccionado = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el país a actualizar:",
                "ACTUALIZAR PAÍS",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]);

        int idSeleccionado = Integer.parseInt(seleccionado.split(" - ")[0]);

        String nombreActual = seleccionado.split(" - ")[1];
        String nuevoNombre  = JOptionPane.showInputDialog("Ingrese el nuevo nombre:", nombreActual);
        String nuevaCapital = JOptionPane.showInputDialog("Ingrese la nueva capital:");

        try (PreparedStatement stmtUpdate = conectado.prepareStatement(
                "UPDATE pais SET nombre = ?, capital = ? WHERE idPais = ?")) {
            stmtUpdate.setString(1, nuevoNombre);
            stmtUpdate.setString(2, nuevaCapital);
            stmtUpdate.setInt(3, idSeleccionado);

            int resultado = stmtUpdate.executeUpdate();
            if (resultado > 0)
                JOptionPane.showMessageDialog(null, "País actualizado con éxito.");
            else
                JOptionPane.showMessageDialog(null, "No se pudo actualizar el país.");
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Comuniquese con el Administrador para solicitar ayuda");
        System.out.println("ACTUALIZAR ERROR: " + e);
    }
}
  
  public void inhabilitarPais() {
    try {
        
        ArrayList<String[]> registros = new ArrayList<>();
        String sentenciaSQL = "SELECT idPais, Nombre FROM pais";
        ejecutar = conectado.prepareCall(sentenciaSQL);
        ResultSet res = ejecutar.executeQuery();

        while (res.next()) {
            String[] Apais = new String[2];
            Apais[0] = res.getInt("idPais") + "";
            Apais[1] = res.getString("Nombre");
            registros.add(Apais);
        }

        Object[] opciones = new Object[registros.size()];
        for (int i = 0; i < registros.size(); i++) {
            opciones[i] = registros.get(i)[0] + " - " + registros.get(i)[1];
        }

        String seleccionado = (String) JOptionPane.showInputDialog(
                null,
                "Seleccione el país a inhabilitar:",
                "INHABILITAR PAÍS",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]);

        int idSeleccionado = Integer.parseInt(seleccionado.split(" - ")[0]);

        String sqlUpdate = "UPDATE pais SET estado = 'inactivo' WHERE idPais = ?";
        try (PreparedStatement stmtUpdate = conectado.prepareStatement(sqlUpdate)) {
            stmtUpdate.setInt(1, idSeleccionado);
            int resultado = stmtUpdate.executeUpdate();

            if (resultado > 0) {
                JOptionPane.showMessageDialog(null, "País inhabilitado con éxito.");
            } 
        }

    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Comuniquese con el Administrador para solicitar ayuda");
        System.out.println("INHABILITAR ERROR: " + e);
    }
}
   
 }