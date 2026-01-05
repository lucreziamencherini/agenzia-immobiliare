package it.exolab.model;

public class UtenteResponse {
	
	private Utente dati;
	private String codice;
	private String errore;
	private boolean ok;

	public Utente getDati() {
		return dati;
	}

	public void setDati(Utente dati) {
		this.dati = dati;
	}

	public String getCodice() {
		return codice;
	}

	public void setCodice(String codice) {
		this.codice = codice;
	}

	public String getErrore() {
		return errore;
	}

	public void setErrore(String errore) {
		this.errore = errore;
	}

	public boolean isOk() {
		return ok;
	}

	public void setOk(boolean ok) {
		this.ok = ok;
	}
	
	

}
