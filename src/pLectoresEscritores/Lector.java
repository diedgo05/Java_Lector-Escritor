package pLectoresEscritores;

import java.util.*;
public class Lector extends Thread{
private static Random r = new Random();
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
            Thread.sleep(r.nextInt(200));
            //leyendo
            gestor.closeL(id);
            Thread.sleep(r.nextInt(300));
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
}
