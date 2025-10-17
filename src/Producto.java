class Producto {
    private double precio;
    private String nombre;

    public void setPrecio(double precio) {
        if (precio > 0) {
            this.precio = precio;
            System.out.println("PRECIO CORRECTO");
        } else {
            System.out.println("EL PRECIO NO PUEDE SER MENOR A CERO");
        }
    }
    public double getPrecio() {
        return precio;
    }
    public void setNombre(String nombre) {
        if (nombre != null && !nombre.isEmpty()) {
            this.nombre = nombre;
            System.out.println("PRODUCTO REGISTRADO");
        } else {
            System.out.println("ERROR NO PUEDE ESTAR VACIO");
        }
    }
    public String getNombre() {
        return nombre;
    }
}

