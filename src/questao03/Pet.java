package questao03;

public class Pet {
    int fome;

    public Pet(int fome) {
        this.fome = fome;
    }
    public void alimentar() {

        fome = fome - 10;
        
        if (fome<=0) {
            System.out.println("O pet já está satisfeito. Fome atual: " + fome);
        }
        else if(fome>0) {
            System.out.println("Fome atual: " + fome);
        }
    }
}
