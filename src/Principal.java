import java.io.IOException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        Scanner lectura = new Scanner(System.in);
        ConsultaPelicula consulta = new ConsultaPelicula();
        System.out.println("Introduce el numero de la pelicula que quieras consultar: ");

        try {
            var numeroDePelicula = Integer.valueOf(lectura.nextInt());
            Pelicula pelicula = consulta.buscaPelicula(numeroDePelicula);
            System.out.println("Pelicula: " + pelicula);
            GeneradorDeArchivo generador = new GeneradorDeArchivo();
            generador.guardarJson(pelicula);
        }catch (NumberFormatException e){
            System.out.println("Error al intentar consultar el numero de la pelicula" + e.getMessage());
        } catch (RuntimeException | IOException e) {
            System.out.println(e.getMessage());
            System.out.println("Finalizando la Aplicacion");
        }
    }
}
