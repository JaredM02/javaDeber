public class Mascota {
    
    String nombre;
    String especie;
    int edad;
    public Mascota (String nombre, String especie, int edad){ // Constructor

        this.nombre = nombre; // Se guarda en el atributo nombre el valor recibido por el constructor
        this.especie = especie; // Se guarda en el atributo especie el valor recibido por el constructor 
        this.edad = edad; //  Se guarda en el atributo edad el valor recibido por el constructor 
    }

    public void mostrarInfo(){ // Metodo que imprime la informacion de la mascota 

        System.out.println("Nombre: " + nombre); // Mostramos el nombre de la mascota 
        System.out.println("Especie: " + especie); // Mostramos la especie de la mascota 
        System.out.println("Edad en años: " + edad); // Mostramos la edad de la mascota 
    }

}
