import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            System.out.println("--------------|| GUIA ||--------------");
            System.out.println("1. Aplicacion de GET y SET");
            System.out.println("2. Correccion de errores de encapsulamiento");
            System.out.println("3. Cambiar de forma incorrecta valores");
            System.out.println("4. Escenario combinado: públicos, privados, solo get y solo set");
            System.out.println("5. Salir");
            System.out.println("Ingrese su opcion: ");
            int opcion  = sc.nextInt();
            sc.nextLine();
            if(opcion == 1){
                System.out.println("--------------|| PARTE 1 ||--------------");
                Persona persona = new Persona();
                while(true){
                    System.out.println("Ingrese su nombre: ");
                    String nombre = sc.nextLine();
                    persona.setNombre(nombre);
                    if(persona.getNombre() != null && !persona.getNombre().isEmpty()){
                        break;
                    }
                }while(true){
                    System.out.println("Ingrese su edad: ");
                    int edad = sc.nextInt();
                    persona.setEdad(edad);
                    sc.nextLine();
                    if(edad > 0){
                        break;
                    }
                }while(true){
                    System.out.println("Ingrese su profesion: ");
                    String profesion = sc.nextLine();
                    persona.setProfesion(profesion);
                    if(persona.getProfesion() != null && !persona.getProfesion().isEmpty()){
                        break;
                    }
                }
                System.out.println("Nombre: " + persona.getNombre());
                System.out.println("Edad: " + persona.getEdad());
                System.out.println("Profesión: " + persona.getProfesion());
                System.out.println("-------------||FINALIZANDO||-------------");
            }else if(opcion == 2){
                System.out.println("--------------|| PARTE 2 ||--------------");
                Producto  producto = new Producto();
                while(true){
                    System.out.println("Ingrese el nombre: ");
                    String nombre = sc.nextLine();
                    producto.setNombre(nombre);
                    if(producto.getNombre() != null && !producto.getNombre().isEmpty()){
                        break;
                    }
                }while(true){
                    System.out.println("Ingrese su edad: ");
                    int precio = sc.nextInt();
                    producto.setPrecio(precio);
                    sc.nextLine();
                    if(precio > 0){
                        break;
                    }
                }
                System.out.println("Producto: " + producto.getNombre());
                System.out.println("Precio: " + producto.getPrecio());
                System.out.println("-------------||FINALIZANDO||-------------");
            }else if(opcion == 3){
                System.out.println("--------------|| PARTE 3 ||--------------");
                System.out.println("Ingrese el nombre del Titular: ");
                String titular = sc.nextLine();
                CuentaBancaria c = new CuentaBancaria(titular);
                while(true){
                    System.out.println("--------------|| CUENTA DE "+titular+" ||--------------");
                    System.out.println("1. Deposito");
                    System.out.println("2. Retirar");
                    System.out.println("3. Salir");
                    System.out.print("Ingrese una opcion: ");
                    int opc = sc.nextInt();
                    sc.nextLine();
                    if(opc == 1){
                        System.out.println("Ingrese la cantidad a depositar: ");
                        double deposito = sc.nextDouble();
                        c.depositar(deposito);
                        System.out.println("Saldo disponible: "+c.getSaldo());
                    }else if(opc == 2){
                        System.out.println("Ingrese la cantidad a retirar: ");
                        double retirar = sc.nextDouble();
                        c.retirar(retirar);
                        System.out.println("Saldo disponible: "+c.getSaldo());
                    }else if(opc == 3){
                        break;
                    }else{
                        System.out.println("Opcion incorrecta");
                    }
                }
                System.out.println("-------------||FINALIZANDO||-------------");
            }else if(opcion == 4){
                System.out.println("--------------|| PARTE 4 ||--------------");
                Vehiculo v = new Vehiculo();
                System.out.println("Ingrese la marca del vehículo: ");
                String marca = sc.nextLine();
                System.out.println("Ingrese el modelo del vehículo: ");
                String modelo = sc.nextLine();
                v.setModelo(modelo);
                System.out.println("Ingrese el codigo del vehiculo: ");
                String codigo = sc.nextLine();
                v.setCodigoSeguridad(codigo);
                while(true){
                    System.out.print("Ingrese color (rojo, azul, blanco): ");
                    String color = sc.nextLine();
                    v.setColor(color);
                    if(v.getColor() != null && !v.getColor().isEmpty()){
                        break;
                    }
                }
                System.out.println("Marca: " + marca);
                System.out.println("Modelo: " + v.getModelo());
                System.out.println("Velocidad Máxima: " + v.getVelocidadMaxima() + " km/h");
                System.out.println("Color: " +v.getColor());
                System.out.println("Codigo de Seguridad: "+v.getCodigoSeguridad());
                System.out.println("-------------||FINALIZANDO||-------------");
            }else if(opcion == 5){
                System.out.println("Gracias por usar nuestro sistema :D");
                break;
            }else{
                System.out.println("Opcion incorrecta");
            }
        }
    }
}