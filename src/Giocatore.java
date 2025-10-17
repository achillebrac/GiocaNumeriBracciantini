public class Giocatore extends Thread {

private String nome;
private int punteggio;

public Giocatore(String nome){
    this.nome=nome;
    this.punteggio = 0;

    }
    private void gioca() {


    }
    private void comunica() {
    System.out.println("sono il giocatore "+ this.nome);
    }
    public void run(){
    comunica();
    gioca();
    comunica();
    }
}
