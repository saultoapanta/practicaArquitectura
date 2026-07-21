package vista;

import com.mycompany.practicaarquitectura.modelo.Direccion;
import com.mycompany.practicaarquitectura.modelo.Pais;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import controlador.ConexionBDD;
import controlador.direccionControlador;
import controlador.paisControlador;
import javax.swing.JOptionPane;

public class Main {
    
    public static void main(String[] args) { 
        //Objeto Pais
        //Pais p = new Pais();
        paisControlador controlador = new paisControlador();
//        p.setNombre(JOptionPane.showInputDialog("Ingrese el nombre del País"));
//        p.setCapital(JOptionPane.showInputDialog("Ingrese el nombre de la capital"));
//        controlador.insertarPais(p);
//        ArrayList<String[]> lista = controlador.obtenerPaises();
//        Object[] opciones = new Object[lista.size()];
//        
//        for (int i = 0; i < lista.size(); i++) {
//            opciones[i] = lista.get(i)[1]; // nombre del país
//        }
//        for (String[] pais : lista) {
//            System.out.println(
//                    pais[1]);
//        }
//        String paisSeleccionado = (String)  JOptionPane.showInputDialog(null,"Escoja su país","PAÍSES",JOptionPane.QUESTION_MESSAGE,null,opciones,opciones[0]);
//        System.out.println("Seleccionó: " + paisSeleccionado);
       //controlador.imprimirPaises();
        
        //actualizar pais
       //controlador.actualizarPais();
        
        //inhabilitar pais
        //controlador.inhabilitarPais();
//        
        
//        // Estudiante
//        Estudiante e=new Estudiante();
//        e.setNombre(JOptionPane.showInputDialog("ingrese su nombre : "));
//        e.setApellido(JOptionPane.showInputDialog("ingrese su apellido : "));
//        //pedir cedula hasta q sea correcta
//        boolean cedulaValida = false;
//        while (!cedulaValida) {
//            String cedula = JOptionPane.showInputDialog("ingrese su cedula : ");
//            try {
//                e.setCedula(cedula);
//                cedulaValida = true;
//            } catch (CedException ex) {
//                JOptionPane.showMessageDialog(null, ex.getMessage(), "Cédula inválida", JOptionPane.ERROR_MESSAGE);
//            }
//        }
//        
//         //objeto direccion
//        Direccion dir = new Direccion();
//        dir.setCalle(JOptionPane.showInputDialog("ingrese su calle : "));
//        dir.setCiudad(JOptionPane.showInputDialog("ingrese su ciudad : "));
//        dir.setCoDpostal(Integer.parseInt(JOptionPane.showInputDialog("ingrese su codigo postal : ")));
//        dir.setPais(p);
//        e.setDireccion(dir);
//        System.out.println(e.toString());
//        JOptionPane.showMessageDialog(null, e.toString());
//        
//
//         //TESTING DE LA CONEXIÓN
        ConexionBDD prueb1=new ConexionBDD();
       prueb1.conectar();    
    
    
    Pais paisSeleccionado = seleccionarPais(controlador);
        if (paisSeleccionado == null) {
            JOptionPane.showMessageDialog(null, "No se puede continuar sin un país");
            return;
        }
        
    Direccion d = new Direccion();
    direccionControlador control = new direccionControlador();
    d.setCalle(JOptionPane.showInputDialog(null, "ingrese su calle "));
    d.setCiudad(JOptionPane.showInputDialog(null, "ingrese su ciudad "));
    d.setCoDpostal(Integer.parseInt(JOptionPane.showInputDialog(null, "ingrese el codigo postal ")));
    d.setPais(paisSeleccionado);
    control.insertarDireccion(d);  
    
    }
    private static Pais seleccionarPais(paisControlador controlador) {
        ArrayList<String[]> lista = controlador.obtenerPaises();
 
        if (lista == null || lista.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No hay países registrados");
            return null;
        }
 
        Object[] opciones = new Object[lista.size()];
        for (int i = 0; i < lista.size(); i++) {
            opciones[i] = lista.get(i)[1]; // nombre del país
        }
 
        String nombreSeleccionado = (String) JOptionPane.showInputDialog(
                null,
                "Escoja su país",
                "PAÍSES",
                JOptionPane.QUESTION_MESSAGE,
                null,
                opciones,
                opciones[0]
        );
 
        if (nombreSeleccionado == null) {
            JOptionPane.showMessageDialog(null, "Debe seleccionar un país");
            return seleccionarPais(controlador); // vuelve a preguntar
        }
 
        for (String[] fila : lista) {
            if (fila[1].equals(nombreSeleccionado)) {
                Pais p = new Pais();
                p.setIdPais(Integer.parseInt(fila[0]));
                p.setNombre(fila[1]);
                p.setCapital(fila[2]);
                return p;
            }
        }
 
        return null;
    
    }
}  