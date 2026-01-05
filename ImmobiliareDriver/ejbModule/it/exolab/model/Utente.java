package it.exolab.model;

import javax.validation.constraints.Email;
import javax.validation.constraints.NotNull;

public class Utente {

	private Long id;
	private String nome;
	private String cognome;
	private String email;
	private String password;
	private String telefono;

	private Long ruolo_id;
	

	public Long getRuolo_id() {
		return ruolo_id;
	}

	public void setRuolo_id(Long ruolo_id) {
		this.ruolo_id = ruolo_id;
	}

	public Utente() {
		
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getCognome() {
		return cognome;
	}

	public void setCognome(String cognome) {
		this.cognome = cognome;
	}


	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getTelefono() {
		return telefono;
	}

	public void setTelefono(String telefono) {
		this.telefono = telefono;
	}


	
	
}
