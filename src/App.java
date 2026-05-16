import java.util.Scanner;
import java.util.Random;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        Random rd = new Random();

        //Creacion de variables
        int puntajeJugador = 0;
        int puntajePC = 0;
        int resultado, eleccionPC, eleccionJugador;
        char respuestaJugar;
        String[] opcionesPC = {"Piedra", "Papel", "Tijeras"};

        // Juego
        do{
        System.out.println("\n===================================");
        System.out.println("----- Piedra, Papel o Tijeras -----");
        System.out.println("===================================\n");

        System.out.print("1. Piedra\n2. Papel\n3. Tijeras\n\n>> ");
        eleccionJugador = sc.nextInt();
        eleccionPC = rd.nextInt(3);

        resultado = evaluarResultados(eleccionJugador, eleccionPC, opcionesPC);

        if (resultado == 1){
            puntajeJugador++;
        }
        else if (resultado == 2){
            puntajePC++;
        }

        System.out.println("\n¿Deseas jugar otra ronda? (S/N)");
        System.out.print(">> ");
        respuestaJugar = sc.next().toUpperCase().charAt(0);

        }while (respuestaJugar == 'S');

        System.out.println("\n----- Fin del juego -----");

        mostrarMarcador(puntajeJugador, puntajePC);

        sc.close();
    }

    // Metodos temporales
        public static int evaluarResultados(int eleccionJugador, int eleccionPC, String[] opcionesPC){


            // Empate
            if ((eleccionJugador - 1) == eleccionPC){
                System.out.println("\nEleccion del Jugador: " + opcionesPC[eleccionJugador - 1]);
                System.out.println("Eleccion del PC: " + opcionesPC[eleccionPC]);
                System.out.println("\nes un EMPATE!");
                return 0;
            }
            // Ganar
            else if ((eleccionJugador - 1) == 0 && eleccionPC == 2 ||
            (eleccionJugador - 1) == 1 && eleccionPC == 0 ||
            (eleccionJugador - 1) == 2 && eleccionPC == 1){
                System.out.println("\nEleccion del Jugador: " + opcionesPC[eleccionJugador - 1]);
                System.out.println("Eleccion del PC: " + opcionesPC[eleccionPC]);

                System.out.println("\nGanaste tú!! :)");
                return 1;

            }
            // Perder
            else{
                System.out.println("\nEleccion del Jugador: " + opcionesPC[eleccionJugador - 1]);
                System.out.println("Eleccion del PC: " + opcionesPC[eleccionPC]);

                System.out.println("\n¡Ganó la PC!");
                return 2;
            }
        }

        public static void mostrarMarcador(int puntajeJugador, int puntajePC){
            System.out.println("\n===========================");
            System.out.println("----- Marcador Final ------");
            System.out.println("===========================\n");

            System.out.println(">> Puntaje tú: " + puntajeJugador);
            System.out.println(">> Puntaje PC: " + puntajePC);
            System.out.println("---------------------------\n");
        }
            
    }