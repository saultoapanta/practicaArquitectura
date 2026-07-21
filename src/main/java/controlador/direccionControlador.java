package controlador;

import com.mycompany.practicaarquitectura.modelo.Direccion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JOptionPane;
import com.mycompany.practicaarquitectura.modelo.Pais;
import controlador.paisControlador;
import java.util.ArrayList;

public class direccionControlador {

    ConexionBDD conectar = new ConexionBDD();
    Connection conectado = (Connection) conectar.conectar();
    PreparedStatement ejecutar;
    ResultSet resultado;

    public void insertarDireccion(Direccion d) {
        try {
            String sentenciaSQL = "INSERT INTO direccion(calle,ciudad, codPostal, id_pais)values "
                    + "('" + d.getCalle() + "','" + d.getCiudad() + "','" + d.getCoDpostal() + "','" + d.getPais().getIdPais() + "');";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            int res = ejecutar.executeUpdate();
            if (res > 0) {
                JOptionPane.showMessageDialog(null,
                        "Direccion Creado con éxito");
                ejecutar.close();
            } else {
                JOptionPane.showMessageDialog(null,
                        "La direccion no ha sido creado,"
                        + " revise que los datos ingresados sean correctos");
            }
            conectado.close();

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, "Comuniquese con el Administrador para solicitar ayuda");
            System.out.println("---------------" + e);
        }

    }

    public ArrayList<String[]> imprimirDireccion() {
        ArrayList<String[]> lDireccion = new ArrayList<>();
        try {
            String sentenciaSQL = "SELECT * FROM vw_direcciones_paises";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] listaDir = new String[5];
                listaDir[0] = res.getString("calle");
                listaDir[1] = res.getString("ciudad");
                listaDir[2] = res.getInt("codPostal") + "";
                listaDir[3] = res.getString("Pais");
                listaDir[4] = res.getString("Capital");
                lDireccion.add(listaDir);
            }
            ejecutar.close();
            conectado.close();
            return lDireccion;
        } catch (SQLException e) {
            System.out.println("------" + e);
        }
        return lDireccion;

    }

    public void actualizarDir() {
        try {
            ArrayList<String[]> registros = new ArrayList<>();
            String sentenciaSQL = "SELECT * FROM direccion";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] listaDir = new String[5];
                listaDir[0] = res.getString("idDireccion") + "";
                listaDir[1] = res.getString("calle");
                listaDir[2] = res.getString("ciudad");
                listaDir[3] = res.getInt("codPostal") + "";
                listaDir[4] = res.getString("id_pais") + "";
                registros.add(listaDir);
            }

            Object[] opciones = new Object[registros.size()];
            for (int i = 0; i < registros.size(); i++) {
                opciones[i] = registros.get(i)[0] + " - " + registros.get(i)[1] + " - " + registros.get(i)[2] + " - " + registros.get(i)[3];
            }

            String seleccionado = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione la direcicon a actualizar:",
                    "ACTUALIZAR  DIRECCíON",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            int idSeleccionado = Integer.parseInt(seleccionado.split(" - ")[0]);

            String calleActual = seleccionado.split(" - ")[1];
            String ciudadActual = seleccionado.split(" - ")[2];
            String codPostalAct = seleccionado.split(" - ")[3];
            String nuevaCalle = JOptionPane.showInputDialog("Ingrese la nueva calle", calleActual);
            String nuevaCiudad = JOptionPane.showInputDialog("Ingrese la nueva ciudad", ciudadActual);
            String nuevoCodStr = JOptionPane.showInputDialog("ingrese el nuevo cod postal", codPostalAct);
            int nuevoCod = Integer.parseInt(nuevoCodStr);

            try (PreparedStatement stmtUpdate = conectado.prepareStatement(
                    "UPDATE direccion SET calle = ?, ciudad = ?, codPostal = ? WHERE idDireccion = ?")) {
                stmtUpdate.setString(1, nuevaCalle);
                stmtUpdate.setString(2, nuevaCiudad);
                stmtUpdate.setInt(3, nuevoCod);
                stmtUpdate.setInt(4, idSeleccionado);

                int resultado = stmtUpdate.executeUpdate();
                if (resultado > 0) {
                    JOptionPane.showMessageDialog(null, "Direccion actualizado con éxito.");
                } else {
                    JOptionPane.showMessageDialog(null, "No se pudo actualizar la Direccion.");
                }
            }
            ejecutar.close();
            conectado.close();

        } catch (SQLException e) {
            System.out.println("------" + e);
        }
    }

    public void EliminarDir() {
        try {
            ArrayList<String[]> registros = new ArrayList<>();
            String sentenciaSQL = "SELECT * FROM direccion";
            ejecutar = conectado.prepareCall(sentenciaSQL);
            ResultSet res = ejecutar.executeQuery();

            while (res.next()) {
                String[] lista = new String[5];
                lista[0] = res.getString("idDireccion") + "";
                lista[1] = res.getString("calle");
                lista[2] = res.getString("ciudad");
                lista[3] = res.getString("codPostal") + "";
                lista[4] = res.getString("id_pais") + "";
                registros.add(lista);
            }

            Object[] opciones = new Object[registros.size()];
            for (int i = 0; i < registros.size(); i++) {
                opciones[i] = registros.get(i)[0] + " - " + registros.get(i)[1] + " - " + registros.get(i)[2] + " - " + registros.get(i)[3];
            }

            String seleccionado = (String) JOptionPane.showInputDialog(
                    null,
                    "Seleccione la direcicon a elimiar",
                    "ELIMINAR  DIRECCíON",
                    JOptionPane.QUESTION_MESSAGE,
                    null,
                    opciones,
                    opciones[0]);

            int idSeleccionado = Integer.parseInt(seleccionado.split(" - ")[0]);

            String sqlDelete = "DELETE FROM direccion WHERE idDireccion = ?";
            try (PreparedStatement stmtDelete = conectado.prepareCall(sqlDelete)) {
                stmtDelete.setInt(1, idSeleccionado);
                int resultado = stmtDelete.executeUpdate();

                if (resultado > 0) {
                    JOptionPane.showMessageDialog(null, "Dirección eliminada con éxito.");
                } else {
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar la dirección.");
                }
                ejecutar.close();
                conectado.close();
            }

        } catch (SQLException e) {
            System.out.println("--------" + e);
        }
    }
}
