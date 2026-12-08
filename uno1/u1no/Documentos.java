package u1no;

import java.util.Scanner;

public class Documentos {

    Scanner sc = new Scanner(System.in);

    String archivo = null;
    String usuario = null;
    int hojas = 0;

    public Documentos() {

    }

    public Documentos(String archivo, String usuario, int hojas) {
        this.archivo = archivo;
        this.usuario = usuario;
        this.hojas = hojas;
    }

    public String getArchivo(Documentos doc) {
        return doc.archivo;
    }

    public String getUsuario(Documentos doc) {
        return doc.usuario;
    }

    public int getHojas(Documentos doc) {
        return doc.hojas;
    }

    public void setArchivo(String archivo) {
        System.out.println("Ingrese el nombre del archivo: ");
        this.archivo = sc.next();
    }

    public void setUsuario(String usuario) {
        System.out.println("Ingrese el nombre del usuario: ");
        this.usuario = sc.next();
    }

    public void setHojas(int hojas) {
        System.out.println("Ingrese el numero de hojas: ");
        this.hojas = sc.nextInt();
    }

}
