package pintura;

public class Cone {
	
	private Circulo circulo;
	private double altura;
	private double linhaLateral;
	
	public Cone(Circulo circulo, double altura) {
		this.setCirculo(circulo);
		this.setAltura(altura);
		this.setLinhaLateral(circulo, altura);
	}
	public Circulo getCirculo() {
		return circulo;
	}
	public void setCirculo(Circulo circulo) {
		this.circulo = circulo;
	}
	public void setAltura(double altura) {
		this.altura = altura;
	}
	public double getAltura() {
		return altura;
	}
	public double getLinhaLateral() {
		return linhaLateral;
	}
	public void setLinhaLateral(Circulo circulo, double altura) {
		// A^2 = B^2 + C^2
		double linha = Math.sqrt(Math.pow(circulo.getRaio(), 2)+Math.pow(altura, 2));
		this.linhaLateral = linha;
	}
	
	public double getcalcAreaTotal() {
		double raio = this.circulo.getRaio();
		double linha = this.getLinhaLateral();
		double calcAreaTotal = Math.PI* raio * (raio + linha);
		return calcAreaTotal;
	}
	public double getcalcArealateral() {
		double raio = this.circulo.getRaio();
		double linha = this.getLinhaLateral();
		double areaLateral = Math.PI* raio * linha;
		return areaLateral;
	}

}
