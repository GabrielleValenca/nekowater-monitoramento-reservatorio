package app;

import java.util.Random;
import dao.ReservatorioDAO;

public class SimuladorInsert {

    public static void main(String[] args) {

        ReservatorioDAO dao = new ReservatorioDAO();
        Random random = new Random();

        int idReservatorio = 1; 
        int capacidade = 5000;

        while (true) {

            // gera um nível aleatório entre 0 e capacidade
            int nivel = random.nextInt(capacidade + 1);

            verificarAlerta(nivel, capacidade);

            // insere no histórico
            dao.inserirLeitura(idReservatorio, nivel);

            try {
                Thread.sleep(5000); // a cada 5 segundos
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    public static void verificarAlerta(int nivel, int capacidade) {

        double porcentagem = (nivel * 100.0) / capacidade;

        if (porcentagem < 20) {
            System.out.println("ALERTA: Nível MUITO BAIXO (" + (int)porcentagem + "%)");
        }
        else if (porcentagem > 80) {
            System.out.println(" ALERTA: Nível MUITO ALTO (" + (int)porcentagem + "%)");
        }
        else {
            System.out.println("Nível dentro do normal (" + (int)porcentagem + "%)");
        }
    }
    
}
    

