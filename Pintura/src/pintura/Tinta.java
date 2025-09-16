package pintura;

public class Tinta {
	
	static final double VALOR_TIPO1 = 238.90;
	static final double VALOR_TIPO2 = 467.98;
	static final double VALOR_TIPO3 = 758.34;
	static final double RENDIMENTO_TINTA = 3.45;
	static final double LITRO_POR_LATA = 18;
	
	public double qtdTinta(double area) {
		double qtdTinta = area / RENDIMENTO_TINTA;
		return qtdTinta;
	}
	public int qtdLatas(double qtdTinta) {
		double dvalor = qtdTinta / LITRO_POR_LATA;
		int qtdLatas = (int) Math.round(dvalor);
		return qtdLatas;
	}
	public String valorTotalTinta(int qtdLatas, int tipo) {
		
		double dvalor;
		String valor;
		
		switch (tipo) {
			case 1:
				dvalor = qtdLatas * VALOR_TIPO1;
				valor = String.valueOf(dvalor);
				return valor;
			case 2:
				dvalor = qtdLatas * VALOR_TIPO2;
				valor = String.valueOf(dvalor);
				return valor;
			case 3:
				dvalor = qtdLatas * VALOR_TIPO3;
				valor = String.valueOf(dvalor);
				return valor;
			default: 
				return "tipo inválido";
				
				
		}
	}
}
