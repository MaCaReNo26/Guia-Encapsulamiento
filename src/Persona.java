import java.util.Scanner;

public class Persona {
    private String nombre;
    private String profesion;
    private int edad;

    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isEmpty()) {
            this.nombre = nombre;
            System.out.println("NOMBRE AGREGADO CORRECTAMENTE");
        } else {
            System.out.println("ERROR NO PUEDE ESTAR VACIO");
        }

    }
    public void setProfesion(String profesion) {
        if (profesion != null && !profesion.isEmpty()) {
            this.profesion = profesion;
            System.out.println("PROFESION AGREGADA CON EXITO");
        } else {
            System.out.println("ERROR NO PUEDE ESTAR VACIO");
        }
    }
    public void setEdad(int edad) {
        if (edad > 0) {
            this.edad = edad;
            System.out.println("EDAD AGREGADA CON EXITO");
        } else {
            System.out.println("LA EDAD NO PUEDE SER MENOR A CERO");
        }
    }
    public String getNombre() {
        return nombre;
    }
    public String getProfesion() {
        return profesion;
    }
    public int getEdad() {
        return edad;
    }
}
