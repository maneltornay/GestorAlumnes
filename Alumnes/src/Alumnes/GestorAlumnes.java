package Alumnes;

import java.util.Arrays;

public class GestorAlumnes {
	private Alumne[] alumnes = new Alumne[1];

	public void afegir(Alumne a) {
		if (this.alumnes[0]!=null)this.alumnes = Arrays.copyOf(this.alumnes, this.alumnes.length + 1);
		this.alumnes[this.alumnes.length - 1] = a;
	}

	public void mostrar() {
		for (Alumne a : alumnes) {
			System.out.println(a);
		}
	}
}
