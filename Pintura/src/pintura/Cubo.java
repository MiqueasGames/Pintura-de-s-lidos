package pintura;

public class Cubo {

	private double lado;
	private double volume;
	private double diagonal;
	private double areaFace;
	private double cubo;
	
	public Cubo(double lado) {
		this.setLado(lado);
		this.calcTotal();
	}
	
	public double getLado() {
		return lado;
	}
	public void setLado(double lado) {
		this.lado = lado;
	}
	public double getVolume() {
		return volume;
	}
	public void setVolume(double volume) {
		this.volume = volume;
	}
	public double getDiagonal() {
		return diagonal;
	}
	public void setDiagonal(double diagonal) {
		this.diagonal = diagonal;
	}
	public void setMontaquadrado(double areaFace) {
		this.areaFace = areaFace;
	}
	public double setMontaQuadrado() {
		return areaFace;
	}
	public double getCubo() {
		return cubo;
	}
	public void setCubo(double cubo) {
		this.cubo = cubo;
	}
	
	public void calcTotal(){
		
		this.areaFace = this.lado * this.lado;
		 
		this.volume = Math.pow(lado, 3);
	
		this.diagonal = lado * Math.sqrt(3);
		 
		this.cubo = 6 * Math.pow(lado, 2);
	}
	
}
