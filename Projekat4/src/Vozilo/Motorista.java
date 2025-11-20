package Vozilo;

public abstract class Motorista {

	
	private String id;
	private int maxBrzina;
	
	protected Motorista(String id, int maxBrzina){
		this.id = id;
		this.maxBrzina = maxBrzina;
	
}
	public String getId() {
		return id;
	}
	public void setId(String id) {
		this.id = id;
	}
	public int getMaxBrzina() {
		return maxBrzina;
	}
	public void setMaxBrzina(int maxBrzina) {
		this.maxBrzina = maxBrzina;
	}
	  public void info() {
	        System.out.println("ID vozila: " + id);
	        System.out.println("Maksimalna brzina: " + maxBrzina + " km/h");
	    }

}


