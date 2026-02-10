
package formularioregistro;

import javax.swing.JOptionPane;


public class Validacion {
    private static String nombre, correo, contra;

    public Validacion() {
        Validacion.nombre = "";
        Validacion.contra = "";
        Validacion.correo = "";
    }
    
   
    public static boolean validarCorreo(String correo) {
        String dominio[] = {".com", ".net", ".org"};
        int contador = 0;
        for(int i = 0; i < correo.length(); i++) {
                if(correo.charAt(i) == '@') contador++; }
        for (int i = 0; i < dominio.length; i++){
            if(dominio[i].equals(correo.substring(correo.length() - 4, correo.length()))) contador++;}
        if(contador == 2) return true;
        else return false; }
  
    public static boolean validarContra(String contra) { 
         if(contra.length() >= 8 ) return true;
         else return false; }
    
    public static void almacenar(String nombre, String correo, String contra) {
       Validacion.nombre = nombre;
       Validacion.correo = correo;
       Validacion.contra = contra;
    }

    public static String getNombre() {
        return nombre;
    }

    public static void setNombre(String nombre) {
        Validacion.nombre = nombre;
    }

    public static String getCorreo() {
        return correo;
    }

    public static void setCorreo(String correo) {
        Validacion.correo = correo;
    }

    public static String getContra() {
        return contra;
    }

    public static void setContra(String contra) {
        Validacion.contra = contra;
    }
    
}
