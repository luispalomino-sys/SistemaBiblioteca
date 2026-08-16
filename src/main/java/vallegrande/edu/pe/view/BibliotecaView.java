package vallegrande.edu.pe.view;

import vallegrande.edu.pe.controller.AutorController;
import vallegrande.edu.pe.model.Autor;

import java.util.List;
import java.util.Scanner;

public class BibliotecaView {
    private AutorController autorController;
    private Scanner scanner;

    public BibliotecaView() {
        this.autorController = new AutorController();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        int opcion = 0;
        do {
            System.out.println("\n===== SISTEMA DE BIBLIOTECA =====");
            System.out.println("1. Registrar Autor");
            System.out.println("2. Listar Autores");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                opcion = -1;
            }

            switch (opcion) {
                case 1:
                    registrarAutorView();
                    break;
                case 2:
                    listarAutoresView();
                    break;
                case 3:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente nuevamente.");
            }
        } while (opcion != 3);
    }

    private void registrarAutorView() {
        System.out.print("\nIngrese el nombre del autor: ");
        String nombre = scanner.nextLine();

        if (autorController.registrarAutor(nombre)) {
            System.out.println("✅ Autor registrado correctamente.");
        } else {
            System.out.println("❌ Error: El nombre del autor no puede estar vacío.");
        }
    }

    private void listarAutoresView() {
        List<Autor> autores = autorController.listarAutores();
        if (autores.isEmpty()) {
            System.out.println("⚠️ No hay autores registrados.");
        } else {
            System.out.println("\n--- LISTA DE AUTORES ---");
            for (int i = 0; i < autores.size(); i++) {
                System.out.println((i + 1) + ". " + autores.get(i).getNombre());
            }
        }
    }
}