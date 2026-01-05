package it.exolab.ejb;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

@Local
public interface UtenteEJBLocal {
	
	 void insert(Utente utente) throws BusinessException;

	 void updatePassword(Utente utente) throws BusinessException;
	    
	 Utente findById(Long id) throws BusinessException;
	 
	 boolean esisteEmail(String email) throws BusinessException;

}
