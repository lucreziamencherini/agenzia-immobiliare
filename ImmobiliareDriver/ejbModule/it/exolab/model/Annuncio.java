package it.exolab.model;

public class Annuncio {
	
	private Long id;
	private String data_pubblicazione;
	private String data_rimozione;
	private Long citta_id;
	private Long utente_id;
	private Long tipologia_immobile_id;
	private Long tipologia_annuncio_id;
	private String titolo;
	private String descrizione;
	private String spese_aggiuntive;
	private Integer prezzo;
	private String zona;
    private Integer mq;
    private Integer numero_stanze;
    private Integer piano;
    private Integer esiste_ascensore;
    private Integer esiste_garage;
    private Integer esiste_posto_auto_assegnato;
    private Integer esiste_terrazzo;
    private Integer numero_visualizzazioni;

    public Annuncio() {
    	
    }

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getData_pubblicazione() {
		return data_pubblicazione;
	}

	public void setData_pubblicazione(String data_pubblicazione) {
		this.data_pubblicazione = data_pubblicazione;
	}

	public String getData_rimozione() {
		return data_rimozione;
	}

	public void setData_rimozione(String data_rimozione) {
		this.data_rimozione = data_rimozione;
	}

	public Long getCitta_id() {
		return citta_id;
	}

	public void setCitta_id(Long citta_id) {
		this.citta_id = citta_id;
	}

	public Long getUtente_id() {
		return utente_id;
	}

	public void setUtente_id(Long utente_id) {
		this.utente_id = utente_id;
	}

	public Long getTipologia_immobile_id() {
		return tipologia_immobile_id;
	}

	public void setTipologia_immobile_id(Long tipologia_immobile_id) {
		this.tipologia_immobile_id = tipologia_immobile_id;
	}

	public Long getTipologia_annuncio_id() {
		return tipologia_annuncio_id;
	}

	public void setTipologia_annuncio_id(Long tipologia_annuncio_id) {
		this.tipologia_annuncio_id = tipologia_annuncio_id;
	}

	public String getTitolo() {
		return titolo;
	}

	public void setTitolo(String titolo) {
		this.titolo = titolo;
	}

	public String getDescrizione() {
		return descrizione;
	}

	public void setDescrizione(String descrizione) {
		this.descrizione = descrizione;
	}

	public String getSpese_aggiuntive() {
		return spese_aggiuntive;
	}

	public void setSpese_aggiuntive(String spese_aggiuntive) {
		this.spese_aggiuntive = spese_aggiuntive;
	}

	public Integer getPrezzo() {
		return prezzo;
	}

	public void setPrezzo(Integer prezzo) {
		this.prezzo = prezzo;
	}

	public String getZona() {
		return zona;
	}

	public void setZona(String zona) {
		this.zona = zona;
	}

	public Integer getMq() {
		return mq;
	}

	public void setMq(Integer mq) {
		this.mq = mq;
	}

	public Integer getNumero_stanze() {
		return numero_stanze;
	}

	public void setNumero_stanze(Integer numero_stanze) {
		this.numero_stanze = numero_stanze;
	}

	public Integer getPiano() {
		return piano;
	}

	public void setPiano(Integer piano) {
		this.piano = piano;
	}

	public Integer getEsiste_ascensore() {
		return esiste_ascensore;
	}

	public void setEsiste_ascensore(Integer esiste_ascensore) {
		this.esiste_ascensore = esiste_ascensore;
	}

	public Integer getEsiste_garage() {
		return esiste_garage;
	}

	public void setEsiste_garage(Integer esiste_garage) {
		this.esiste_garage = esiste_garage;
	}

	public Integer getEsiste_posto_auto_assegnato() {
		return esiste_posto_auto_assegnato;
	}

	public void setEsiste_posto_auto_assegnato(Integer esiste_posto_auto_assegnato) {
		this.esiste_posto_auto_assegnato = esiste_posto_auto_assegnato;
	}

	public Integer getEsiste_terrazzo() {
		return esiste_terrazzo;
	}

	public void setEsiste_terrazzo(Integer esiste_terrazzo) {
		this.esiste_terrazzo = esiste_terrazzo;
	}

	public Integer getNumero_visualizzazioni() {
		return numero_visualizzazioni;
	}

	public void setNumero_visualizzazioni(Integer numero_visualizzazioni) {
		this.numero_visualizzazioni = numero_visualizzazioni;
	}
    
    
}
