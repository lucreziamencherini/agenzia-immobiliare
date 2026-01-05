package it.exolab.model;

import java.io.Serializable;

public class Ruolo implements Serializable{
	
	private Long id;
	private String nome;
	
	public Ruolo() {
		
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
	
	

}
