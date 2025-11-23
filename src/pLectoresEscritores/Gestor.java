package pLectoresEscritores;

public class Gestor {

private int nLectores = 0;
private boolean hayEscritor = false;
private int nEscritor = 0;


public synchronized void openL(int id) throws InterruptedException{
    while(hayEscritor || nEscritor > 0) {
        wait();
        }
    nLectores++;
    System.out.println("Lector " + id + " entrando...");

}
public synchronized void closeL (int id) {
        System.out.println("Lector " + id + " saliendo...");
        nLectores--;
        if (nLectores == 0) notifyAll();
    }
public synchronized void openE (int id) throws InterruptedException {
    while (hayEscritor || nLectores > 0) {
        wait();
    }
    hayEscritor = true;
    nEscritor++;
    System.out.println("Escritor " + id + " entrando...");
}
public synchronized void closeE (int id) {
    nEscritor--;
    System.out.println("Escritor " + id + " saliendo...");
    hayEscritor = false;
    notifyAll();
}

}
