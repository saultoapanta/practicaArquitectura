package vista;

import com.mycompany.practicaarquitectura.modelo.Pais;
import java.util.ArrayList;

import javax.swing.JOptionPane;

import controlador.ConexionBDD;
import controlador.paisControlador;
import javax.swing.JOptionPane;

public class Main {
    
    public static void main(String[] args) { 
        //Objeto Pais
        //Pais p = new Pais();
        //paisControlador controlador = new paisControlador();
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
    }
    
    
    public static void crudPaises() {
       paisControlador control = new paisControlador();
       String[] opciones = {"Ingresar", "Eliminar", "Actualizar", "Ver", "Salir"};
        Object seleccion = JOptionPane.showInputDialog(null,
            "Seleccione una opcion", "Opciones",
            JOptionPane.QUESTION_MESSAGE, null, opciones, "Mostrar");

        if (seleccion == null) return;
        
       switch (seleccion.toString()) {
            case "Ingresar":
                Pais nuevo = new Pais();
                nuevo.setNombre(JOptionPane.showInputDialog("Ingrese el nombre del pais"));
                nuevo.setCapital(JOptionPane.showInputDialog("Ingrese la capital"));
                control.insertarPais(nuevo);
                break;
            case "Eliminar":
                int idE = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del pais a eliminar"));
                control.inhabilitarPais();
                break;
            case "Actualizar":
                int idA = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el ID del pais a actualizar"));
                String nomA = JOptionPane.showInputDialog("Ingrese el nuevo nombre");
                String capA = JOptionPane.showInputDialog("Ingrese la nueva capital");
                control.actualizarPais();
                break;
            case "Ver":
                
                break;
            case "Salir":
                break;
        }
    }

}

    