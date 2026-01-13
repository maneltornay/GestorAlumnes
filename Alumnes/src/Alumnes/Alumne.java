package Alumnes;

public class Alumne {
	private String nom;
    private int edat;
    private String email;

    public Alumne(String nom, int edat, String email) {
        this.nom = nom;
        this.edat = edat;
        this.email = email;
    }

    public String getNom() { return nom; }
    public int getEdat() { return edat; }
    public String getEmail() { return email; }

    public boolean esMajorEdat() {
        return edat >= 18;
    }

    @Override
    public String toString() {
        return nom + " - " + email + " (" + edat + ")";
    }
}
