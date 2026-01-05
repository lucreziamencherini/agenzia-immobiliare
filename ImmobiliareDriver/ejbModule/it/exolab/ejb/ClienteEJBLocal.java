package it.exolab.ejb;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

@Local
public interface ClienteEJBLocal {

	
	void updatePassword(Utente model) throws BusinessException ;
}
