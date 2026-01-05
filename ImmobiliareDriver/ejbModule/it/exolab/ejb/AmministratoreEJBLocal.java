package it.exolab.ejb;

import java.util.List;

import javax.ejb.Local;

import it.exolab.exception.BusinessException;
import it.exolab.model.Utente;

@Local
public interface AmministratoreEJBLocal {
	
	void insert(Utente model) throws BusinessException;
	
	void updateCliente(Utente model) throws BusinessException;
	
	void updatePassword(Utente model)  throws BusinessException;
	
	List<Utente> findAllClienti() throws BusinessException;
	
	Utente findById(Long id) throws BusinessException;
	

}
