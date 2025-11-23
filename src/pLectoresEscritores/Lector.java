package pLectoresEscritores;

public class Lector extends Thread{

private Gestor gestor;
private int id;

public Lector(Gestor gestor, int id) {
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
