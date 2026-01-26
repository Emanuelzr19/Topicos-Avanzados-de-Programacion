/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package generadorRFC;

/**
 *
 * @author manez
 */
public class Validacion {
    
    public static boolean validarNombre(String nombre) {
        if (nombre == null) return false;

        nombre = nombre.trim();
        if (nombre.isEmpty() || nombre.length() < 2) return false;

        return nombre.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ]+(\\s[A-Za-zÁÉÍÓÚáéíóúÑñ]+)*$");
    }
     public static boolean validarApellido(String apellido) {
        if (apellido == null) {
            return false;
        }

        apellido = apellido.trim();

        if (apellido.isEmpty() || apellido.length() < 2) {
            return false;
        }

        return apellido.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ]+(\\s[A-Za-zÁÉÍÓÚáéíóúÑñ]+)*$");
    }

    public static boolean validarDomicilio(String domicilio) {
        if (domicilio == null) {
            return false;
        }

        domicilio = domicilio.trim();

        if (domicilio.isEmpty() || domicilio.length() < 5) {
            return false;
        }

        return domicilio.matches("^[A-Za-zÁÉÍÓÚáéíóúÑñ0-9\\s#.,-]+$");
    }

    public static boolean validarDia(int dia) {
        return dia >= 1 && dia <= 31;
    }

    public static boolean validarAnio(int anio) {
        int anioActual = java.time.Year.now().getValue();
        return anio >= 1900 && anio <= anioActual;
    }
}
