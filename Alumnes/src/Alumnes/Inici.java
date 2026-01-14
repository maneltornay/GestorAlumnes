package Alumnes;

public class Inici {

    public static void main(String[] args) {
        GestorAlumnes gestor = new GestorAlumnes();

        gestor.afegir(new Alumne("Laia", 19, "laia@mail.com"));
        gestor.afegir(new Alumne("Marc", 16, "marc@mail.com"));

        gestor.mostrar();
    }  
    //Cometari prova
}
