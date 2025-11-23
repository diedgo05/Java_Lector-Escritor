package pLectoresEscritores;

import java.util.Random;

public class Escritor extends Thread{
    private static Random r = new Random();
    private Gestor gestor;
    private int id;

    public Escritor(Gestor gestor, int id) {
        this.gestor = gestor;
        this.id = id;
    }
    public void run() {
        while(true){
            try {
                gestor.openE(id);
                Thread.sleep(r.nextInt(200));
                //leyendo
                gestor.closeE(id);
                Thread.sleep(r.nextInt(300));
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
