package questao06;

public class Guerreiro {
    int vida;
    int escudo;
    int dano;

    public Guerreiro(int vida, int escudo, int dano) {
        this.vida = vida;
        this.escudo = escudo;
        this.dano = dano;
    }

    public void receberDano() {
        System.out.println("Seu guerreiro recebeu " +dano+ " de dano!");

        int novoEscudo = escudo - dano;
        dano = dano - escudo;
        
        if (novoEscudo <= 0) {
            novoEscudo = 0;
            vida = vida - dano;
            if (vida < 0) {
                vida = 0;
            }
        }
        System.out.println("Escudo atual: " +novoEscudo);
        System.out.println("Vida atual: " +vida);
    }
}