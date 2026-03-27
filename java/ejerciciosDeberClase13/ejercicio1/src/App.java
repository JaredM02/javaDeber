/* 
Ejericio - Clase, Objeto, Atributos, Constructor y Metodos
Autor: Martin Correa
Enunciado:
    Crea una clase llamada Mascota que represente una mascota sencilla.
    La clase debe tener los siguientes atributos:
        • nombre
        • especie
        • edad
    Lo que debes hacer
    1. Crear la clase Mascota.
    2. Declarar sus atributos.
    3. Crear un constructor para inicializar los datos.
    4. Crear un método llamado mostrarInfo() que imprima la información de la
    mascota.
    5. En la clase principal App, crear dos objetos de tipo Mascota.
    6. Mostrar en consola la información de las dos mascotas.
*/

public class App {
    public static void main(String[] args) throws Exception {
        
        Mascota mascota1 = new Mascota("Sanson", "Conejo", 2); // Creamos el primer objeto usando el Constructor 
        Mascota mascota2 = new Mascota("Jilguero", "Loro", 5); // Creamos el segundo objeto usando el Constructor


        System.out.println("*** Primera Mascota ***"); // Presentamos en pantalla un titulo para la primera mascota
        mascota1.mostrarInfo(); // Llamamos al metodo para mostrarInfo de mascota1
        
        System.out.println(); // Salto de linea

        System.out.println("*** Segunda Mascota ***"); // Presentamos en pantalla un titulo para la segunda mascota
        mascota2.mostrarInfo();// Llamamos al metodo para mostrarInfo de mascota2

        System.out.println(); // Salto de linea
    }
}
