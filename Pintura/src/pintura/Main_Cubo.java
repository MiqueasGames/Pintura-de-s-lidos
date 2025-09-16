package pintura;

import java.util.Scanner;

public class Main_Cubo {
	public static void main(String[]args) {
		Scanner en = new Scanner(System.in);
		
		double lado = 2;
		Cubo cubo1 = new Cubo(lado);
		Tinta tinta1 = new Tinta();
		int tipoTinta = 1;
		double litros1 = tinta1.qtdtinta(cubo1.calcTotal());
	}

}
