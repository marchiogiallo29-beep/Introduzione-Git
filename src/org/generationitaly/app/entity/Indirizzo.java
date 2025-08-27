package org.generationitaly.app.entity;

public class Indirizzo {

	private long id;

	private String via;
	private String numeroCivico;
	private String cap;
	private String comune;
	private String provincia;

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getVia() {
		return via;
	}

	public void setVia(String via) {
		this.via = via;
	}

	public String getNumeroCivico() {
		return numeroCivico;
	}

	public void setNumeroCivico(String numeroCivico) {
		this.numeroCivico = numeroCivico;
	}

	public String getCap() {
		return cap;
	}

	public void setCap(String cap) {
		this.cap = cap;
	}

	public String getComune() {
		return comune;
	}

	public void setComune(String comune) {
		this.comune = comune;
	}

	public String getProvincia() {
		return provincia;
	}

	public void setProvincia(String provincia) {
		this.provincia = provincia;
	}

	@Override
	public String toString() {
		return "Indirizzo [id=" + id + ", via=" + via + ", numeroCivico=" + numeroCivico + ", cap=" + cap + ", comune="
				+ comune + ", provincia=" + provincia + "]";
	}
	
	

}
