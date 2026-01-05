package it.exolab.mapper;

import it.exolab.model.Utente;

public interface UtenteMapper {
	
	 void insert(Utente utente);
	 
	 void updatePassword(Utente utente);
	 
	 Utente findById(Long id);
	
	   Utente findByEmail(String email);
		
	
		    
}
