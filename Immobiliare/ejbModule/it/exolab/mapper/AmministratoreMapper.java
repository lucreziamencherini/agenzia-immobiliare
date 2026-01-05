package it.exolab.mapper;

import java.util.List;

import it.exolab.model.Utente;

public interface AmministratoreMapper {
	
	void insert(Utente model);
	
	void updateCliente(Utente model);
	
	void updatePassword(Utente model);
	
	List<Utente> findAllClienti();
	
	Utente findById(Long id);
	
	Utente findByEmail(String email);
	
	
	

}
