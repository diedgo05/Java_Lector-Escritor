package pLectoresEscritores;

public class Escritor extends Thread{

    private Gestor gestor;
    private int id;

    public Escritor(Gestor gestor, int id) {
        this.gestor = gestor;
        this.id = id;
    }
    public void run() {
        while(true){
            try {
                gestor.openL(id);
                //leyendo
                gestor.closeL(id);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

        }
    }
}
