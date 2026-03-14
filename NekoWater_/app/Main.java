package app;

import dao.ReservatorioDAO;
import model.Reservatorio;

public class Main {

    public static void main(String[] args) {

        ReservatorioDAO dao = new ReservatorioDAO();

        // 1. Cadastrar reservatório
        Reservatorio r1 = new Reservatorio("Reservatório Principal", 5000, 3000);
        dao.inserir(r1);

        // 2. Listar todos
        System.out.println("\n--- Reservatórios Cadastrados ---");
        dao.listarTodos().forEach(System.out::println);

        // 3. Atualizar nível
        dao.atualizarNivel(1, 4500);

        System.out.println("\nApós atualização:");
        dao.listarTodos().forEach(System.out::println);
    }

    
}
