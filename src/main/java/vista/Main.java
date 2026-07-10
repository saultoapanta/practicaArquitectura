package vista;

import com.mycompany.practicaarquitectura.modelo.Pais;
import com.mycompany.practicaarquitectura.modelo.Direccion;
import com.mycompany.practicaarquitectura.modelo.Persona;
import controlador.ConexionBDD;
import controlador.paisControlador;
import javax.swing.JOptionPane;

public class Main {

    public static void main(String[] args) {
        // Objeto Pais
//        Pais p = new Pais();
//        p.setCapital("Quito");
//        p.setNombre("Ecuador");
//     //OBJETO O INSTANCIA DE DIRECCION
//        DIreccion d=new Direccion();
//        d.setCalle("Bolívar");
//        d.setCiudad("Ibarra");
//        d.setCoDpostal(100100);
//        d.setPais(p);
//        System.out.println(d.toString());

        paisControlador controlador = new paisControlador();
        controlador.imprimirPaises();
    }
//        
//        // Estudiante
//        Estudiante e = new Estudiante();
//        e.setNombre(JOptionPane.showInputDialog("Ingrese su Nombre"));
//        e.setApellido(JOptionPane.showInputDialog("Ingrese su apellido"));
//        int cedula = 0;
//        boolean cedulaValida = false;
//        while (!cedulaValida) {
//          try { String inputCedula = JOptionPane.showInputDialog("Ingrese su cedula");
//           if (inputCedula == null) {
//           break;}
//                cedula = Integer.parseInt(inputCedula);
//                if (e.validarCedulaEcuatoriana(inputCedula)) {
//                    cedulaValida = true;} 
//                else {JOptionPane.showMessageDialog(null, "La cedula ingresada no es valida en Ecuador.");}
//    } 
//          catch (NumberFormatException error) {JOptionPane.showMessageDialog(null, "Solo se permiten números.");
//            }
//        }
//        e.setCedula(cedula); 
//        DIreccion dir = new DIreccion();
//        dir.setCalle(JOptionPane.showInputDialog("Ingrese su direccion"));
//        dir.setCiudad(JOptionPane.showInputDialog("Ingrese la Ciudad de residencia"));
//        
//        try {
//            dir.setCoDpostal(Integer.parseInt(JOptionPane.showInputDialog("Ingrese su codigo postal")));
//        } catch (NumberFormatException error) { JOptionPane.showMessageDialog(null, "Solo se permiten números.");
//            dir.setCoDpostal(0);
//        }
//        
//        dir.setPais(p);
//        e.setDireccion(dir);
//        JOptionPane.showMessageDialog(null, e.toString());
//        System.out.println(e.toString());

         //TESTING DE LA CONEXIÓN
        //ConexionBDD prueba=new ConexionBDD();
        //prueba.conectar();
        //
        

//        Pais p = new Pais();
//        p.setCapital(JOptionPane.showInputDialog("Ingrese el capital del pais"));
//        p.setNombre(JOptionPane.showInputDialog("Ingrese el nombbre de la capital"));
//        
//      PaisControlador pa1=new PaisControlador();
//        pa1.insertarPais(p);
}            

