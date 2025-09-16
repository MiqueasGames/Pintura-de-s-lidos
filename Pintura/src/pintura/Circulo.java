package pintura;

public class Circulo {
	
	private double raio;
	
	public Circulo(double raio) {
		this.setRaio(raio);
	}
	
	public double getRaio() {
		return this.raio;
	}
	
	public void setRaio(double raio) {
		this.raio  = raio;
	}
	
	public double getAreaCirculo() {
		double AreaCirculo = Math.PI * Math.pow(this.raio, 2);
		return AreaCirculo;
	}

}
