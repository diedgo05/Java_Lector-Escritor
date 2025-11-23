import pLectoresEscritores.Escritor;
import pLectoresEscritores.Gestor;
import pLectoresEscritores.Lector;

public class Main {
    public static void main(String[] args) {
        Gestor gestor = new Gestor();
        Escritor[] esc = new Escritor[5];
        Lector[] lec = new Lector[10];

        for (int i = 0; i< esc.length; i++) {
            esc[i] = new Escritor(gestor, i);
        }
        for (int i = 0; i< lec.length; i++) {
            lec[i] = new Lector(gestor, i);
        }
        for (int i = 0; i< esc.length; i++) {
            esc[i].start();
        }
        for (int i = 0; i< lec.length; i++) {
            lec[i].start();
        }
    }
}