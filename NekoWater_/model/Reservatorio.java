package model;

public class Reservatorio {
    private int idReservatorio;
    private String nome;
    private int capacidade;
    private int nivelAtual;

     public Reservatorio() {}
    
    public Reservatorio(String nome, int capacidade, int nivelAtual){
        this.nome = nome;
        this.capacidade = capacidade;
        this.nivelAtual = nivelAtual;   

    }

   
    public int getIdReservatorio() { 
        return idReservatorio;
    }
    public void setIdReservatorio(int idReservatorio) { 
        this.idReservatorio = idReservatorio; 
    }

    public String getNome() { 
        return nome; 
    }
    public void setNome(String nome) {
         this.nome = nome; 
    }

    public int getCapacidade() {
         return capacidade; 
    }
    public void setCapacidade(int capacidade) {
         this.capacidade = capacidade;
    }

    public int getNivelAtual() { 
        return nivelAtual;
    }
    public void setNivelAtual(int nivelAtual) {
         this.nivelAtual = nivelAtual; 
    }
    @Override
    public String toString() {
        return "Reservatorio: " + nome +
               " | Capacidade: " + capacidade +
               " | Nível Atual: " + nivelAtual;
    }

   
}

