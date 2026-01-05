package it.exolab.model;

public class FiltroAnnuncio {
	
	 private Long tipologia_annuncio_id;
	    private Long tipologia_immobile_id;
	    private Long citta_id;
	    private Integer prezzo_min;
	    private Integer prezzo_max;
	    private Integer mq_min;
	    private Integer stanze_min;
	    private Integer esiste_ascensore;
	    private Integer esiste_garage;
	    private Integer esiste_terrazzo;
	    private Integer esiste_posto_auto;
	    private String zona;
	    private String titolo;
	    private Integer senza_spese;
	    private String ordinamento;

	    public FiltroAnnuncio() {
	    }

	  

	    public Long getTipologia_annuncio_id() {
	        return tipologia_annuncio_id;
	    }

	    public void setTipologia_annuncio_id(Long tipologia_annuncio_id) {
	        this.tipologia_annuncio_id = tipologia_annuncio_id;
	    }

	    public Long getTipologia_immobile_id() {
	        return tipologia_immobile_id;
	    }

	    public void setTipologia_immobile_id(Long tipologia_immobile_id) {
	        this.tipologia_immobile_id = tipologia_immobile_id;
	    }

	    public Long getCitta_id() {
	        return citta_id;
	    }

	    public void setCitta_id(Long citta_id) {
	        this.citta_id = citta_id;
	    }

	    public Integer getPrezzo_min() {
	        return prezzo_min;
	    }

	    public void setPrezzo_min(Integer prezzo_min) {
	        this.prezzo_min = prezzo_min;
	    }

	    public Integer getPrezzo_max() {
	        return prezzo_max;
	    }

	    public void setPrezzo_max(Integer prezzo_max) {
	        this.prezzo_max = prezzo_max;
	    }

	    public Integer getMq_min() {
	        return mq_min;
	    }

	    public void setMq_min(Integer mq_min) {
	        this.mq_min = mq_min;
	    }

	    public Integer getStanze_min() {
	        return stanze_min;
	    }

	    public void setStanze_min(Integer stanze_min) {
	        this.stanze_min = stanze_min;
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

	    public Integer getEsiste_terrazzo() {
	        return esiste_terrazzo;
	    }

	    public void setEsiste_terrazzo(Integer esiste_terrazzo) {
	        this.esiste_terrazzo = esiste_terrazzo;
	    }

	    public Integer getEsiste_posto_auto() {
	        return esiste_posto_auto;
	    }

	    public void setEsiste_posto_auto(Integer esiste_posto_auto) {
	        this.esiste_posto_auto = esiste_posto_auto;
	    }

	    public String getZona() {
	        return zona;
	    }

	    public void setZona(String zona) {
	        this.zona = zona;
	    }

	    public String getTitolo() {
	        return titolo;
	    }

	    public void setTitolo(String titolo) {
	        this.titolo = titolo;
	    }

	    public Integer getSenza_spese() {
	        return senza_spese;
	    }

	    public void setSenza_spese(Integer senza_spese) {
	        this.senza_spese = senza_spese;
	    }

	    public String getOrdinamento() {
	        return ordinamento;
	    }

	    public void setOrdinamento(String ordinamento) {
	        this.ordinamento = ordinamento;
	    }
	

}
