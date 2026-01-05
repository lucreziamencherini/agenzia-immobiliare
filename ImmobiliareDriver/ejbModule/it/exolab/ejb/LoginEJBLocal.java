package it.exolab.ejb;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

@Local
public interface LoginEJBLocal {
	
	Utente find(Utente utente) throws BusinessException;

	String homePerRuolo(Utente utente);

}
