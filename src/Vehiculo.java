public class Vehiculo {
    public String marca;
    private String modelo;
    private double velocidadMaxima;
    private String codigoSeguridad = "HYAC18";
    private String color;

    public Vehiculo() {
        this.marca = "Toyota";
        this.modelo = "Accent";
        this.velocidadMaxima = 18;
    }
    public void setModelo(String modelo) {
        if (modelo != null && !modelo.isEmpty()) {
            this.modelo = modelo;
            System.out.println("MODELO CAMBIADO CORRECTAMENTE");
        } else {
            System.out.println("ERROR NO PUEDE ESTAR VACIO");
        }
    }
    public String getModelo() {
        return modelo;
    }
    public double getVelocidadMaxima() {
        return velocidadMaxima;
    }
    public void setCodigoSeguridad(String codigoSeguridad) {
        if (codigoSeguridad != null && !codigoSeguridad.isEmpty()) {
            this.codigoSeguridad = codigoSeguridad;
            System.out.println("CODIGO AGREGADO CORRECTAMENTE");
        } else {
            System.out.println("ERROR NO PUEDE ESTAR VACIO");
        }
    }
    public String getCodigoSeguridad() {
        return "No puedes ver el codigo";
    }
    public void setColor(String color) {
        if (color != null && !color.isEmpty()) {
            if (color.equalsIgnoreCase("rojo") || color.equalsIgnoreCase("azul") || color.equalsIgnoreCase("blanco")) {
                this.color = color;
                System.out.println("COLOR AGREGADO CORRECTAMENTE");
            }else{
                System.out.println("Color no valido solo esta permitido rojo, azul y blanco");
            }
        }else{
            System.out.println("ERROR NO PUEDE ESTAR VACIO");
        }
    }
    public String getColor() {
        return color;
    }
}
