package pintura;

import java.util.Scanner;

public class Main {
	public static void main(String[]args) {
		Scanner en = new Scanner(System.in);
		
		double raio1 = 2;
		Circulo circulo1 = new Circulo(raio1);
		double altura1 = 4;
		Cone cone1 = new Cone(circulo1, altura1);
		Tinta tinta1 = new Tinta();
		int tipoTinta1 = 1;
		double litros1 = tinta1.qtdTinta(cone1.getcalcAreaTotal());
		int latas1 = tinta1.qtdLatas(litros1);
		String preco1 = tinta1.valorTotalTinta(latas1, tipoTinta1);
		
		System.out.println("Raio: " + circulo1.getRaio() + 	"\n" +
							"Altura: " + cone1.getAltura() + "\n" + 
							"Nível: " + tipoTinta1 +
							" \n------------------------- \n" +
							"Geratriz: " + cone1.getLinhaLateral() + "\n"
							+ "------------------------- \n" + 
							"Area do fundo: " + circulo1.getAreaCirculo() + "\n" +
							"Area lateral cone: " + cone1.getcalcArealateral() + "\n" +
							"Area total: " + cone1.getcalcAreaTotal() + "\n" + 
							"------------------------- \n" + 
							"Litros: " + litros1 + "\n" +
							"Latas: " + latas1 +"\n" +
							"------------------------- \n" + 
							"Preço: " + preco1);
		en.close();
	}
	
	
}
